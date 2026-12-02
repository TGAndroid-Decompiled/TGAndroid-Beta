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
public final class c23 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final byte f = 15;
    public static final a23 g = new Object();
    public static final b23 h = new b23((byte) 0);
    public static final p03 i = new p03((byte) 3);
    public final AtomicInteger a = new AtomicInteger(0);
    public final zf4 b;
    public final gd1 c;
    public final q03 d;

    public c23(zf4 zf4Var, gd1 gd1Var, q03 q03Var) {
        this.b = zf4Var;
        this.c = gd1Var;
        this.d = q03Var;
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

    public final u13 a(String str, q90 q90Var) {
        String str2 = q90Var.b;
        if (Build.VERSION.SDK_INT >= 37 && (str2.equals("crash") || str2.equals("ndk-crash"))) {
            return (u13) Optional.of(this.b.b(str, "profiling-manager-info")).filter(new lh((byte) 4)).flatMap(new w00((byte) 5)).map(new dg1(q90Var, (byte) 1)).orElse(q90Var);
        }
        return q90Var;
    }

    public final ArrayList c() {
        ArrayList arrayList = new ArrayList();
        zf4 zf4Var = this.b;
        arrayList.addAll(zf4.g(((File) zf4Var.f).listFiles()));
        arrayList.addAll(zf4.g(((File) zf4Var.h).listFiles()));
        b23 b23Var = h;
        Collections.sort(arrayList, b23Var);
        List g2 = zf4.g(((File) zf4Var.e).listFiles());
        Collections.sort(g2, b23Var);
        arrayList.addAll(g2);
        return arrayList;
    }

    public final NavigableSet d() {
        return new TreeSet(zf4.g(((File) this.b.d).list())).descendingSet();
    }

    public final void e(u13 u13Var, String str, boolean z) {
        String str2;
        zf4 zf4Var = this.b;
        int i2 = this.c.c().a.a;
        g.getClass();
        String P = a23.a.P(u13Var);
        String format = String.format(Locale.US, "%010d", Integer.valueOf(this.a.getAndIncrement()));
        if (z) {
            str2 = "_";
        } else {
            str2 = "";
        }
        try {
            g(zf4Var.b(str, jg4.y("event", format, str2)), P);
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not persist event for session " + str, e2);
        }
        p03 p03Var = new p03((byte) 4);
        File file = new File((File) zf4Var.d, str);
        file.mkdirs();
        List<File> g2 = zf4.g(file.listFiles(p03Var));
        Collections.sort(g2, new b23((byte) 1));
        int size = g2.size();
        for (File file2 : g2) {
            if (size > i2) {
                zf4.f(file2);
                size--;
            } else {
                return;
            }
        }
    }
}
