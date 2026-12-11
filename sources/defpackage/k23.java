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
public final class k23 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final byte f = 15;
    public static final i23 g = new Object();
    public static final j23 h = new j23((byte) 0);
    public static final w03 i = new w03((byte) 3);
    public final AtomicInteger a = new AtomicInteger(0);
    public final qg4 b;
    public final rd1 c;
    public final x03 d;

    public k23(qg4 qg4Var, rd1 rd1Var, x03 x03Var) {
        this.b = qg4Var;
        this.c = rd1Var;
        this.d = x03Var;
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

    public final c23 a(String str, ba0 ba0Var) {
        String str2 = ba0Var.b;
        if (Build.VERSION.SDK_INT >= 37 && (str2.equals("crash") || str2.equals("ndk-crash"))) {
            return (c23) Optional.of(this.b.b(str, "profiling-manager-info")).filter(new xh((byte) 4)).flatMap(new g10((byte) 5)).map(new lg1(ba0Var, (byte) 1)).orElse(ba0Var);
        }
        return ba0Var;
    }

    public final ArrayList c() {
        ArrayList arrayList = new ArrayList();
        qg4 qg4Var = this.b;
        arrayList.addAll(qg4.g(((File) qg4Var.f).listFiles()));
        arrayList.addAll(qg4.g(((File) qg4Var.h).listFiles()));
        j23 j23Var = h;
        Collections.sort(arrayList, j23Var);
        List g2 = qg4.g(((File) qg4Var.e).listFiles());
        Collections.sort(g2, j23Var);
        arrayList.addAll(g2);
        return arrayList;
    }

    public final NavigableSet d() {
        return new TreeSet(qg4.g(((File) this.b.d).list())).descendingSet();
    }

    public final void e(c23 c23Var, String str, boolean z) {
        String str2;
        qg4 qg4Var = this.b;
        int i2 = this.c.c().a.a;
        g.getClass();
        String k = i23.a.k(c23Var);
        String format = String.format(Locale.US, "%010d", Integer.valueOf(this.a.getAndIncrement()));
        if (z) {
            str2 = "_";
        } else {
            str2 = "";
        }
        try {
            g(qg4Var.b(str, ah4.y("event", format, str2)), k);
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not persist event for session " + str, e2);
        }
        w03 w03Var = new w03((byte) 4);
        File file = new File((File) qg4Var.d, str);
        file.mkdirs();
        List<File> g2 = qg4.g(file.listFiles(w03Var));
        Collections.sort(g2, new j23((byte) 1));
        int size = g2.size();
        for (File file2 : g2) {
            if (size > i2) {
                qg4.f(file2);
                size--;
            } else {
                return;
            }
        }
    }
}
