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
public final class eh4 implements v79 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object h;

    public eh4(Set set, pt ptVar, String str, String str2, ewa ewaVar) {
        Set unmodifiableSet;
        if (set == null) {
            unmodifiableSet = Collections.EMPTY_SET;
        } else {
            unmodifiableSet = DesugarCollections.unmodifiableSet(set);
        }
        this.b = unmodifiableSet;
        pt ptVar2 = ptVar == null ? Collections.EMPTY_MAP : ptVar;
        this.d = ptVar2;
        this.a = str;
        this.e = str2;
        this.f = ewaVar == null ? ewa.a : ewaVar;
        HashSet hashSet = new HashSet(unmodifiableSet);
        Iterator it = ptVar2.values().iterator();
        if (!it.hasNext()) {
            this.c = DesugarCollections.unmodifiableSet(hashSet);
            return;
        }
        throw j47.l(it);
    }

    public static synchronized void c(File file) {
        synchronized (eh4.class) {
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
    public final Object mo8get() {
        return new cva((hma) ((v79) this.a).mo8get(), (dla) ((v79) this.b).mo8get(), (cla) ((v79) this.c).mo8get(), (q4c) ((v79) this.d).mo8get(), (ea3) ((v79) this.e).mo8get(), (xy8) ((v79) this.f).mo8get(), (a03) ((kx5) this.h).a);
    }

    public eh4(String str, eh4 eh4Var, b57 b57Var) {
        this.d = new sl4(this, false);
        this.e = new sl4(this, true);
        this.f = new wl9((byte) 1);
        this.h = new AtomicMarkableReference(null, false);
        this.a = str;
        this.b = new ln7(eh4Var);
        this.c = b57Var;
    }
}
