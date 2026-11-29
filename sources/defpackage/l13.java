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
public final class l13 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final byte f = 15;
    public static final j13 g = new Object();
    public static final k13 h = new k13((byte) 0);
    public static final yz2 i = new yz2((byte) 3);
    public final AtomicInteger a = new AtomicInteger(0);
    public final je4 b;
    public final d19 c;
    public final zz2 d;

    public l13(je4 je4Var, d19 d19Var, zz2 zz2Var) {
        this.b = je4Var;
        this.c = d19Var;
        this.d = zz2Var;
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

    public final d13 a(String str, t90 t90Var) {
        String str2 = t90Var.b;
        if (Build.VERSION.SDK_INT >= 37 && (str2.equals("crash") || str2.equals("ndk-crash"))) {
            return (d13) Optional.of(this.b.b(str, "profiling-manager-info")).filter(new ei((byte) 4)).flatMap(new x00((byte) 5)).map(new cg1(t90Var, (byte) 1)).orElse(t90Var);
        }
        return t90Var;
    }

    public final ArrayList c() {
        ArrayList arrayList = new ArrayList();
        je4 je4Var = this.b;
        arrayList.addAll(je4.e(((File) je4Var.f).listFiles()));
        arrayList.addAll(je4.e(((File) je4Var.g).listFiles()));
        k13 k13Var = h;
        Collections.sort(arrayList, k13Var);
        List e2 = je4.e(((File) je4Var.e).listFiles());
        Collections.sort(e2, k13Var);
        arrayList.addAll(e2);
        return arrayList;
    }

    public final NavigableSet d() {
        return new TreeSet(je4.e(((File) this.b.d).list())).descendingSet();
    }

    public final void e(d13 d13Var, String str, boolean z) {
        String str2;
        je4 je4Var = this.b;
        int i2 = this.c.c().a.a;
        g.getClass();
        String P = j13.a.P(d13Var);
        String format = String.format(Locale.US, "%010d", Integer.valueOf(this.a.getAndIncrement()));
        if (z) {
            str2 = "_";
        } else {
            str2 = "";
        }
        try {
            g(je4Var.b(str, te4.y("event", format, str2)), P);
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not persist event for session " + str, e2);
        }
        yz2 yz2Var = new yz2((byte) 4);
        File file = new File((File) je4Var.d, str);
        file.mkdirs();
        List<File> e3 = je4.e(file.listFiles(yz2Var));
        Collections.sort(e3, new k13((byte) 1));
        int size = e3.size();
        for (File file2 : e3) {
            if (size > i2) {
                je4.d(file2);
                size--;
            } else {
                return;
            }
        }
    }
}
