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
public final class d23 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final byte f = 15;
    public static final b23 g = new Object();
    public static final c23 h = new c23((byte) 0);
    public static final q03 i = new q03((byte) 3);
    public final AtomicInteger a = new AtomicInteger(0);
    public final ag4 b;
    public final hd1 c;
    public final r03 d;

    public d23(ag4 ag4Var, hd1 hd1Var, r03 r03Var) {
        this.b = ag4Var;
        this.c = hd1Var;
        this.d = r03Var;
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

    public final v13 a(String str, r90 r90Var) {
        String str2 = r90Var.b;
        if (Build.VERSION.SDK_INT >= 37 && (str2.equals("crash") || str2.equals("ndk-crash"))) {
            return (v13) Optional.of(this.b.b(str, "profiling-manager-info")).filter(new mh((byte) 4)).flatMap(new x00((byte) 5)).map(new eg1(r90Var, (byte) 1)).orElse(r90Var);
        }
        return r90Var;
    }

    public final ArrayList c() {
        ArrayList arrayList = new ArrayList();
        ag4 ag4Var = this.b;
        arrayList.addAll(ag4.g(((File) ag4Var.f).listFiles()));
        arrayList.addAll(ag4.g(((File) ag4Var.h).listFiles()));
        c23 c23Var = h;
        Collections.sort(arrayList, c23Var);
        List g2 = ag4.g(((File) ag4Var.e).listFiles());
        Collections.sort(g2, c23Var);
        arrayList.addAll(g2);
        return arrayList;
    }

    public final NavigableSet d() {
        return new TreeSet(ag4.g(((File) this.b.d).list())).descendingSet();
    }

    public final void e(v13 v13Var, String str, boolean z) {
        String str2;
        ag4 ag4Var = this.b;
        int i2 = this.c.c().a.a;
        g.getClass();
        String P = b23.a.P(v13Var);
        String format = String.format(Locale.US, "%010d", Integer.valueOf(this.a.getAndIncrement()));
        if (z) {
            str2 = "_";
        } else {
            str2 = "";
        }
        try {
            g(ag4Var.b(str, en4.x("event", format, str2)), P);
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not persist event for session " + str, e2);
        }
        q03 q03Var = new q03((byte) 4);
        File file = new File((File) ag4Var.d, str);
        file.mkdirs();
        List<File> g2 = ag4.g(file.listFiles(q03Var));
        Collections.sort(g2, new c23((byte) 1));
        int size = g2.size();
        for (File file2 : g2) {
            if (size > i2) {
                ag4.f(file2);
                size--;
            } else {
                return;
            }
        }
    }
}
