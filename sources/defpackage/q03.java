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
public final class q03 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final byte f = 15;
    public static final o03 g = new Object();
    public static final p03 h = new p03((byte) 0);
    public static final dz2 i = new dz2((byte) 3);
    public final AtomicInteger a = new AtomicInteger(0);
    public final ie4 b;
    public final jc1 c;
    public final ez2 d;

    public q03(ie4 ie4Var, jc1 jc1Var, ez2 ez2Var) {
        this.b = ie4Var;
        this.c = jc1Var;
        this.d = ez2Var;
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

    public final i03 a(String str, t80 t80Var) {
        String str2 = t80Var.b;
        if (Build.VERSION.SDK_INT >= 37 && (str2.equals("crash") || str2.equals("ndk-crash"))) {
            return (i03) Optional.of(this.b.b(str, "profiling-manager-info")).filter(new eh((byte) 4)).flatMap(new xz((byte) 5)).map(new ef1(t80Var, (byte) 1)).orElse(t80Var);
        }
        return t80Var;
    }

    public final ArrayList c() {
        ArrayList arrayList = new ArrayList();
        ie4 ie4Var = this.b;
        arrayList.addAll(ie4.g(((File) ie4Var.f).listFiles()));
        arrayList.addAll(ie4.g(((File) ie4Var.h).listFiles()));
        p03 p03Var = h;
        Collections.sort(arrayList, p03Var);
        List g2 = ie4.g(((File) ie4Var.e).listFiles());
        Collections.sort(g2, p03Var);
        arrayList.addAll(g2);
        return arrayList;
    }

    public final NavigableSet d() {
        return new TreeSet(ie4.g(((File) this.b.d).list())).descendingSet();
    }

    public final void e(i03 i03Var, String str, boolean z) {
        String str2;
        ie4 ie4Var = this.b;
        int i2 = this.c.c().a.a;
        g.getClass();
        String R = o03.a.R(i03Var);
        String format = String.format(Locale.US, "%010d", Integer.valueOf(this.a.getAndIncrement()));
        if (z) {
            str2 = "_";
        } else {
            str2 = "";
        }
        try {
            g(ie4Var.b(str, uv6.o("event", format, str2)), R);
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not persist event for session " + str, e2);
        }
        dz2 dz2Var = new dz2((byte) 4);
        File file = new File((File) ie4Var.d, str);
        file.mkdirs();
        List<File> g2 = ie4.g(file.listFiles(dz2Var));
        Collections.sort(g2, new p03((byte) 1));
        int size = g2.size();
        for (File file2 : g2) {
            if (size > i2) {
                ie4.f(file2);
                size--;
            } else {
                return;
            }
        }
    }
}
