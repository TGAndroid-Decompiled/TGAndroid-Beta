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
public final class j13 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final byte f = 15;
    public static final h13 g = new Object();
    public static final i13 h = new i13((byte) 0);
    public static final wz2 i = new wz2((byte) 3);
    public final AtomicInteger a = new AtomicInteger(0);
    public final df4 b;
    public final uc1 c;
    public final xz2 d;

    public j13(df4 df4Var, uc1 uc1Var, xz2 xz2Var) {
        this.b = df4Var;
        this.c = uc1Var;
        this.d = xz2Var;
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

    public final b13 a(String str, d90 d90Var) {
        String str2 = d90Var.b;
        if (Build.VERSION.SDK_INT >= 37 && (str2.equals("crash") || str2.equals("ndk-crash"))) {
            return (b13) Optional.of(this.b.b(str, "profiling-manager-info")).filter(new dh((byte) 4)).flatMap(new j00((byte) 5)).map(new qf1(d90Var, (byte) 1)).orElse(d90Var);
        }
        return d90Var;
    }

    public final ArrayList c() {
        ArrayList arrayList = new ArrayList();
        df4 df4Var = this.b;
        arrayList.addAll(df4.g(((File) df4Var.f).listFiles()));
        arrayList.addAll(df4.g(((File) df4Var.h).listFiles()));
        i13 i13Var = h;
        Collections.sort(arrayList, i13Var);
        List g2 = df4.g(((File) df4Var.e).listFiles());
        Collections.sort(g2, i13Var);
        arrayList.addAll(g2);
        return arrayList;
    }

    public final NavigableSet d() {
        return new TreeSet(df4.g(((File) this.b.d).list())).descendingSet();
    }

    public final void e(b13 b13Var, String str, boolean z) {
        String str2;
        df4 df4Var = this.b;
        int i2 = this.c.c().a.a;
        g.getClass();
        String N = h13.a.N(b13Var);
        String format = String.format(Locale.US, "%010d", Integer.valueOf(this.a.getAndIncrement()));
        if (z) {
            str2 = "_";
        } else {
            str2 = "";
        }
        try {
            g(df4Var.b(str, rw6.o("event", format, str2)), N);
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not persist event for session " + str, e2);
        }
        wz2 wz2Var = new wz2((byte) 4);
        File file = new File((File) df4Var.d, str);
        file.mkdirs();
        List<File> g2 = df4.g(file.listFiles(wz2Var));
        Collections.sort(g2, new i13((byte) 1));
        int size = g2.size();
        for (File file2 : g2) {
            if (size > i2) {
                df4.f(file2);
                size--;
            } else {
                return;
            }
        }
    }
}
