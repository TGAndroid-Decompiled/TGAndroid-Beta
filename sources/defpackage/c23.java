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
    public final bi4 b;
    public final w89 c;
    public final q03 d;

    public c23(bi4 bi4Var, w89 w89Var, q03 q03Var) {
        this.b = bi4Var;
        this.c = w89Var;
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

    public final u13 a(String str, va0 va0Var) {
        String str2 = va0Var.b;
        if (Build.VERSION.SDK_INT >= 37 && (str2.equals("crash") || str2.equals("ndk-crash"))) {
            return (u13) Optional.of(this.b.b(str, "profiling-manager-info")).filter(new nf((byte) 4)).flatMap(new v10((byte) 5)).map(new ug1(va0Var, (byte) 1)).orElse(va0Var);
        }
        return va0Var;
    }

    public final ArrayList c() {
        ArrayList arrayList = new ArrayList();
        bi4 bi4Var = this.b;
        arrayList.addAll(bi4.e(((File) bi4Var.f).listFiles()));
        arrayList.addAll(bi4.e(((File) bi4Var.h).listFiles()));
        b23 b23Var = h;
        Collections.sort(arrayList, b23Var);
        List e2 = bi4.e(((File) bi4Var.e).listFiles());
        Collections.sort(e2, b23Var);
        arrayList.addAll(e2);
        return arrayList;
    }

    public final NavigableSet d() {
        return new TreeSet(bi4.e(((File) this.b.d).list())).descendingSet();
    }

    public final void e(u13 u13Var, String str, boolean z) {
        String str2;
        bi4 bi4Var = this.b;
        int i2 = this.c.c().a.a;
        g.getClass();
        String r0 = a23.a.r0(u13Var);
        String format = String.format(Locale.US, "%010d", Integer.valueOf(this.a.getAndIncrement()));
        if (z) {
            str2 = "_";
        } else {
            str2 = "";
        }
        try {
            g(bi4Var.b(str, zt6.o("event", format, str2)), r0);
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not persist event for session " + str, e2);
        }
        p03 p03Var = new p03((byte) 4);
        File file = new File((File) bi4Var.d, str);
        file.mkdirs();
        List<File> e3 = bi4.e(file.listFiles(p03Var));
        Collections.sort(e3, new b23((byte) 1));
        int size = e3.size();
        for (File file2 : e3) {
            if (size > i2) {
                bi4.d(file2);
                size--;
            } else {
                return;
            }
        }
    }
}
