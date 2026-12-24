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
public final class u23 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final byte f = 15;
    public static final s23 g = new Object();
    public static final t23 h = new t23((byte) 0);
    public static final g13 i = new g13((byte) 3);
    public final AtomicInteger a = new AtomicInteger(0);
    public final eh4 b;
    public final rd1 c;
    public final h13 d;

    public u23(eh4 eh4Var, rd1 rd1Var, h13 h13Var) {
        this.b = eh4Var;
        this.c = rd1Var;
        this.d = h13Var;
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

    public final m23 a(String str, ca0 ca0Var) {
        String str2 = ca0Var.b;
        if (Build.VERSION.SDK_INT >= 37 && (str2.equals("crash") || str2.equals("ndk-crash"))) {
            return (m23) Optional.of(this.b.b(str, "profiling-manager-info")).filter(new yh((byte) 4)).flatMap(new h10((byte) 5)).map(new mg1(ca0Var, (byte) 1)).orElse(ca0Var);
        }
        return ca0Var;
    }

    public final ArrayList c() {
        ArrayList arrayList = new ArrayList();
        eh4 eh4Var = this.b;
        arrayList.addAll(eh4.e(((File) eh4Var.f).listFiles()));
        arrayList.addAll(eh4.e(((File) eh4Var.h).listFiles()));
        t23 t23Var = h;
        Collections.sort(arrayList, t23Var);
        List e2 = eh4.e(((File) eh4Var.e).listFiles());
        Collections.sort(e2, t23Var);
        arrayList.addAll(e2);
        return arrayList;
    }

    public final NavigableSet d() {
        return new TreeSet(eh4.e(((File) this.b.d).list())).descendingSet();
    }

    public final void e(m23 m23Var, String str, boolean z) {
        String str2;
        eh4 eh4Var = this.b;
        int i2 = this.c.c().a.a;
        g.getClass();
        String t = s23.a.t(m23Var);
        String format = String.format(Locale.US, "%010d", Integer.valueOf(this.a.getAndIncrement()));
        if (z) {
            str2 = "_";
        } else {
            str2 = "";
        }
        try {
            g(eh4Var.b(str, ho4.x("event", format, str2)), t);
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not persist event for session " + str, e2);
        }
        g13 g13Var = new g13((byte) 4);
        File file = new File((File) eh4Var.d, str);
        file.mkdirs();
        List<File> e3 = eh4.e(file.listFiles(g13Var));
        Collections.sort(e3, new t23((byte) 1));
        int size = e3.size();
        for (File file2 : e3) {
            if (size > i2) {
                eh4.d(file2);
                size--;
            } else {
                return;
            }
        }
    }
}
