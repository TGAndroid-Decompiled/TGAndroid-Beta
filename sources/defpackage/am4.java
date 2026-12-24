package defpackage;

import android.util.Log;
import j$.util.DesugarCollections;
import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicMarkableReference;
public final class am4 implements le9 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object h;

    public am4(Set set, ru ruVar, String str, String str2, v3b v3bVar) {
        Set unmodifiableSet;
        if (set == null) {
            unmodifiableSet = Collections.EMPTY_SET;
        } else {
            unmodifiableSet = DesugarCollections.unmodifiableSet(set);
        }
        this.b = unmodifiableSet;
        ru ruVar2 = ruVar == null ? Collections.EMPTY_MAP : ruVar;
        this.d = ruVar2;
        this.a = str;
        this.e = str2;
        this.f = v3bVar == null ? v3b.a : v3bVar;
        HashSet hashSet = new HashSet(unmodifiableSet);
        Iterator it = ruVar2.values().iterator();
        if (!it.hasNext()) {
            this.c = DesugarCollections.unmodifiableSet(hashSet);
            return;
        }
        throw yz6.j(it);
    }

    public static synchronized void c(File file) {
        synchronized (am4.class) {
            if (file.exists()) {
                if (file.isDirectory()) {
                    return;
                }
                String str = "Unexpected non-directory file: " + file + "; deleting file and creating new directory.";
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", str, null);
                }
                file.delete();
            }
            if (!file.mkdirs()) {
                Log.e("FirebaseCrashlytics", "Could not create Crashlytics-specific directory: " + file, null);
            }
        }
    }

    public static boolean d(File file) {
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                d(file2);
            }
        }
        return file.delete();
    }

    public static List e(Object[] objArr) {
        if (objArr == null) {
            return Collections.EMPTY_LIST;
        }
        return Arrays.asList(objArr);
    }

    public final void a(String str) {
        File file = new File((File) this.b, str);
        if (file.exists() && d(file)) {
            String str2 = "Deleted previous Crashlytics file system: " + file.getPath();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str2, null);
            }
        }
    }

    public final File b(String str, String str2) {
        File file = new File((File) this.d, str);
        file.mkdirs();
        return new File(file, str2);
    }

    @Override
    public final Object mo24get() {
        return new s2b((yta) ((le9) this.a).mo24get(), (vsa) ((le9) this.b).mo24get(), (usa) ((le9) this.c).mo24get(), (ncc) ((le9) this.d).mo24get(), (tc3) ((le9) this.e).mo24get(), (p59) ((le9) this.f).mo24get(), (k23) ((up4) this.h).b);
    }

    public am4(String str, am4 am4Var, bb7 bb7Var) {
        this.d = new vq4(this, false);
        this.e = new vq4(this, true);
        this.f = new m97((byte) 2);
        this.h = new AtomicMarkableReference(null, false);
        this.a = str;
        this.b = new mt7(am4Var);
        this.c = bb7Var;
    }
}
