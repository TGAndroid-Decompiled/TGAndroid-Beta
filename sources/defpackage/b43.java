package defpackage;

import android.os.Build;
import android.util.Log;
import j$.util.Optional;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NavigableSet;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;
public final class b43 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final byte f = 15;
    public static final z33 g = new Object();
    public static final a43 h = new a43((byte) 0);
    public static final o23 i = new o23((byte) 3);
    public final AtomicInteger a = new AtomicInteger(0);
    public final wk4 b;
    public final le1 c;
    public final p23 d;

    public b43(wk4 wk4Var, le1 le1Var, p23 p23Var) {
        this.b = wk4Var;
        this.c = le1Var;
        this.d = p23Var;
    }

    public static void b(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    public static String f(File file) {
        byte[] bArr = new byte[8192];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int read = fileInputStream.read(bArr);
                if (read > 0) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    String str = new String(byteArrayOutputStream.toByteArray(), e);
                    fileInputStream.close();
                    return str;
                }
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    public static void g(File file, String str) {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), e);
        try {
            outputStreamWriter.write(str);
            outputStreamWriter.close();
        } catch (Throwable th) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final t33 a(String str, na0 na0Var) {
        String str2 = na0Var.b;
        if (Build.VERSION.SDK_INT >= 37 && (str2.equals("crash") || str2.equals("ndk-crash"))) {
            return (t33) Optional.of(this.b.b(str, "profiling-manager-info")).filter(new zh((byte) 4)).flatMap(new m10((byte) 5)).map(new jh1(na0Var, (byte) 1)).orElse(na0Var);
        }
        return na0Var;
    }

    public final ArrayList c() {
        ArrayList arrayList = new ArrayList();
        wk4 wk4Var = this.b;
        arrayList.addAll(wk4.g(((File) wk4Var.f).listFiles()));
        arrayList.addAll(wk4.g(((File) wk4Var.h).listFiles()));
        a43 a43Var = h;
        Collections.sort(arrayList, a43Var);
        List g2 = wk4.g(((File) wk4Var.e).listFiles());
        Collections.sort(g2, a43Var);
        arrayList.addAll(g2);
        return arrayList;
    }

    public final NavigableSet d() {
        return new TreeSet(wk4.g(((File) this.b.d).list())).descendingSet();
    }

    public final void e(t33 t33Var, String str, boolean z) {
        String str2;
        wk4 wk4Var = this.b;
        int i2 = this.c.c().a.a;
        g.getClass();
        String B0 = z33.a.B0(t33Var);
        String format = String.format(Locale.US, "%010d", Integer.valueOf(this.a.getAndIncrement()));
        if (z) {
            str2 = "_";
        } else {
            str2 = "";
        }
        try {
            g(wk4Var.b(str, ny6.m("event", format, str2)), B0);
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not persist event for session " + str, e2);
        }
        o23 o23Var = new o23((byte) 4);
        File file = new File((File) wk4Var.d, str);
        file.mkdirs();
        List<File> g2 = wk4.g(file.listFiles(o23Var));
        Collections.sort(g2, new a43((byte) 1));
        int size = g2.size();
        for (File file2 : g2) {
            if (size > i2) {
                wk4.f(file2);
                size--;
            } else {
                return;
            }
        }
    }
}
