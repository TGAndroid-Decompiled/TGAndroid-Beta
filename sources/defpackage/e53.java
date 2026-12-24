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
public final class e53 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final byte f = 15;
    public static final c53 g = new Object();
    public static final d53 h = new d53((byte) 0);
    public static final q33 i = new q33((byte) 3);
    public final AtomicInteger a = new AtomicInteger(0);
    public final am4 b;
    public final lf1 c;
    public final r33 d;

    public e53(am4 am4Var, lf1 lf1Var, r33 r33Var) {
        this.b = am4Var;
        this.c = lf1Var;
        this.d = r33Var;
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

    public final w43 a(String str, nb0 nb0Var) {
        String str2 = nb0Var.b;
        if (Build.VERSION.SDK_INT >= 37 && (str2.equals("crash") || str2.equals("ndk-crash"))) {
            return (w43) Optional.of(this.b.b(str, "profiling-manager-info")).filter(new zi((byte) 4)).flatMap(new m20((byte) 5)).map(new hi1(nb0Var, (byte) 1)).orElse(nb0Var);
        }
        return nb0Var;
    }

    public final ArrayList c() {
        ArrayList arrayList = new ArrayList();
        am4 am4Var = this.b;
        arrayList.addAll(am4.e(((File) am4Var.f).listFiles()));
        arrayList.addAll(am4.e(((File) am4Var.h).listFiles()));
        d53 d53Var = h;
        Collections.sort(arrayList, d53Var);
        List e2 = am4.e(((File) am4Var.e).listFiles());
        Collections.sort(e2, d53Var);
        arrayList.addAll(e2);
        return arrayList;
    }

    public final NavigableSet d() {
        return new TreeSet(am4.e(((File) this.b.d).list())).descendingSet();
    }

    public final void e(w43 w43Var, String str, boolean z) {
        String str2;
        am4 am4Var = this.b;
        int i2 = this.c.c().a.a;
        g.getClass();
        String H0 = c53.a.H0(w43Var);
        String format = String.format(Locale.US, "%010d", Integer.valueOf(this.a.getAndIncrement()));
        if (z) {
            str2 = "_";
        } else {
            str2 = "";
        }
        try {
            g(am4Var.b(str, yz6.m("event", format, str2)), H0);
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not persist event for session " + str, e2);
        }
        q33 q33Var = new q33((byte) 4);
        File file = new File((File) am4Var.d, str);
        file.mkdirs();
        List<File> e3 = am4.e(file.listFiles(q33Var));
        Collections.sort(e3, new d53((byte) 1));
        int size = e3.size();
        for (File file2 : e3) {
            if (size > i2) {
                am4.d(file2);
                size--;
            } else {
                return;
            }
        }
    }
}
