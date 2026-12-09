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
public final class m23 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final byte f = 15;
    public static final k23 g = new Object();
    public static final l23 h = new l23((byte) 0);
    public static final z03 i = new z03((byte) 3);
    public final AtomicInteger a = new AtomicInteger(0);
    public final rg4 b;
    public final rd1 c;
    public final a13 d;

    public m23(rg4 rg4Var, rd1 rd1Var, a13 a13Var) {
        this.b = rg4Var;
        this.c = rd1Var;
        this.d = a13Var;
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

    public final e23 a(String str, ba0 ba0Var) {
        String str2 = ba0Var.b;
        if (Build.VERSION.SDK_INT >= 37 && (str2.equals("crash") || str2.equals("ndk-crash"))) {
            return (e23) Optional.of(this.b.b(str, "profiling-manager-info")).filter(new yh((byte) 4)).flatMap(new h10((byte) 5)).map(new ng1(ba0Var, (byte) 1)).orElse(ba0Var);
        }
        return ba0Var;
    }

    public final ArrayList c() {
        ArrayList arrayList = new ArrayList();
        rg4 rg4Var = this.b;
        arrayList.addAll(rg4.g(((File) rg4Var.f).listFiles()));
        arrayList.addAll(rg4.g(((File) rg4Var.h).listFiles()));
        l23 l23Var = h;
        Collections.sort(arrayList, l23Var);
        List g2 = rg4.g(((File) rg4Var.e).listFiles());
        Collections.sort(g2, l23Var);
        arrayList.addAll(g2);
        return arrayList;
    }

    public final NavigableSet d() {
        return new TreeSet(rg4.g(((File) this.b.d).list())).descendingSet();
    }

    public final void e(e23 e23Var, String str, boolean z) {
        String str2;
        rg4 rg4Var = this.b;
        int i2 = this.c.c().a.a;
        g.getClass();
        String v = k23.a.v(e23Var);
        String format = String.format(Locale.US, "%010d", Integer.valueOf(this.a.getAndIncrement()));
        if (z) {
            str2 = "_";
        } else {
            str2 = "";
        }
        try {
            g(rg4Var.b(str, bh4.y("event", format, str2)), v);
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not persist event for session " + str, e2);
        }
        z03 z03Var = new z03((byte) 4);
        File file = new File((File) rg4Var.d, str);
        file.mkdirs();
        List<File> g2 = rg4.g(file.listFiles(z03Var));
        Collections.sort(g2, new l23((byte) 1));
        int size = g2.size();
        for (File file2 : g2) {
            if (size > i2) {
                rg4.f(file2);
                size--;
            } else {
                return;
            }
        }
    }
}
