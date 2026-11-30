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
public final class p03 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final byte f = 15;
    public static final n03 g = new Object();
    public static final o03 h = new o03((byte) 0);
    public static final bz2 i = new bz2((byte) 3);
    public final AtomicInteger a = new AtomicInteger(0);
    public final ce4 b;
    public final v09 c;
    public final cz2 d;

    public p03(ce4 ce4Var, v09 v09Var, cz2 cz2Var) {
        this.b = ce4Var;
        this.c = v09Var;
        this.d = cz2Var;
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

    public final h03 a(String str, t80 t80Var) {
        String str2 = t80Var.b;
        if (Build.VERSION.SDK_INT >= 37 && (str2.equals("crash") || str2.equals("ndk-crash"))) {
            return (h03) Optional.of(this.b.b(str, "profiling-manager-info")).filter(new dh((byte) 4)).flatMap(new xz((byte) 5)).map(new ef1(t80Var, (byte) 1)).orElse(t80Var);
        }
        return t80Var;
    }

    public final ArrayList c() {
        ArrayList arrayList = new ArrayList();
        ce4 ce4Var = this.b;
        arrayList.addAll(ce4.e(((File) ce4Var.f).listFiles()));
        arrayList.addAll(ce4.e(((File) ce4Var.g).listFiles()));
        o03 o03Var = h;
        Collections.sort(arrayList, o03Var);
        List e2 = ce4.e(((File) ce4Var.e).listFiles());
        Collections.sort(e2, o03Var);
        arrayList.addAll(e2);
        return arrayList;
    }

    public final NavigableSet d() {
        return new TreeSet(ce4.e(((File) this.b.d).list())).descendingSet();
    }

    public final void e(h03 h03Var, String str, boolean z) {
        String str2;
        ce4 ce4Var = this.b;
        int i2 = this.c.c().a.a;
        g.getClass();
        String O = n03.a.O(h03Var);
        String format = String.format(Locale.US, "%010d", Integer.valueOf(this.a.getAndIncrement()));
        if (z) {
            str2 = "_";
        } else {
            str2 = "";
        }
        try {
            g(ce4Var.b(str, me4.y("event", format, str2)), O);
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not persist event for session " + str, e2);
        }
        bz2 bz2Var = new bz2((byte) 4);
        File file = new File((File) ce4Var.d, str);
        file.mkdirs();
        List<File> e3 = ce4.e(file.listFiles(bz2Var));
        Collections.sort(e3, new o03((byte) 1));
        int size = e3.size();
        for (File file2 : e3) {
            if (size > i2) {
                ce4.d(file2);
                size--;
            } else {
                return;
            }
        }
    }
}
