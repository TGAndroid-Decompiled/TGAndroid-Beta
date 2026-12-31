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
public final class n03 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final byte f = 15;
    public static final l03 g = new Object();
    public static final m03 h = new m03((byte) 0);
    public static final az2 i = new az2((byte) 3);
    public final AtomicInteger a = new AtomicInteger(0);
    public final xf4 b;
    public final n39 c;
    public final bz2 d;

    public n03(xf4 xf4Var, n39 n39Var, bz2 bz2Var) {
        this.b = xf4Var;
        this.c = n39Var;
        this.d = bz2Var;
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

    public final f03 a(String str, qa0 qa0Var) {
        String str2 = qa0Var.b;
        if (Build.VERSION.SDK_INT >= 37 && (str2.equals("crash") || str2.equals("ndk-crash"))) {
            return (f03) Optional.of(this.b.b(str, "profiling-manager-info")).filter(new rf((byte) 4)).flatMap(new q10((byte) 5)).map(new fg1(qa0Var, (byte) 1)).orElse(qa0Var);
        }
        return qa0Var;
    }

    public final ArrayList c() {
        ArrayList arrayList = new ArrayList();
        xf4 xf4Var = this.b;
        arrayList.addAll(xf4.e(((File) xf4Var.f).listFiles()));
        arrayList.addAll(xf4.e(((File) xf4Var.h).listFiles()));
        m03 m03Var = h;
        Collections.sort(arrayList, m03Var);
        List e2 = xf4.e(((File) xf4Var.e).listFiles());
        Collections.sort(e2, m03Var);
        arrayList.addAll(e2);
        return arrayList;
    }

    public final NavigableSet d() {
        return new TreeSet(xf4.e(((File) this.b.d).list())).descendingSet();
    }

    public final void e(f03 f03Var, String str, boolean z) {
        String str2;
        xf4 xf4Var = this.b;
        int i2 = this.c.c().a.a;
        g.getClass();
        String m = l03.a.m(f03Var);
        String format = String.format(Locale.US, "%010d", Integer.valueOf(this.a.getAndIncrement()));
        if (z) {
            str2 = "_";
        } else {
            str2 = "";
        }
        try {
            g(xf4Var.b(str, zo6.o("event", format, str2)), m);
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not persist event for session " + str, e2);
        }
        az2 az2Var = new az2((byte) 4);
        File file = new File((File) xf4Var.d, str);
        file.mkdirs();
        List<File> e3 = xf4.e(file.listFiles(az2Var));
        Collections.sort(e3, new m03((byte) 1));
        int size = e3.size();
        for (File file2 : e3) {
            if (size > i2) {
                xf4.d(file2);
                size--;
            } else {
                return;
            }
        }
    }
}
