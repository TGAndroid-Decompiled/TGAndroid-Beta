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
public final class tl4 implements ie9 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object h;

    public tl4(Set set, pu puVar, String str, String str2, n3b n3bVar) {
        Set unmodifiableSet;
        if (set == null) {
            unmodifiableSet = Collections.EMPTY_SET;
        } else {
            unmodifiableSet = DesugarCollections.unmodifiableSet(set);
        }
        this.b = unmodifiableSet;
        pu puVar2 = puVar == null ? Collections.EMPTY_MAP : puVar;
        this.d = puVar2;
        this.a = str;
        this.e = str2;
        this.f = n3bVar == null ? n3b.a : n3bVar;
        HashSet hashSet = new HashSet(unmodifiableSet);
        Iterator it = puVar2.values().iterator();
        if (!it.hasNext()) {
            this.c = DesugarCollections.unmodifiableSet(hashSet);
            return;
        }
        throw qz6.k(it);
    }

    public static synchronized void c(File file) {
        synchronized (tl4.class) {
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
    public final Object mo11get() {
        return new k2b((rta) ((ie9) this.a).mo11get(), (nsa) ((ie9) this.b).mo11get(), (msa) ((ie9) this.c).mo11get(), (rvd) ((ie9) this.d).mo11get(), (lc3) ((ie9) this.e).mo11get(), (k59) ((ie9) this.f).mo11get(), (c23) ((zo4) this.h).b);
    }

    public tl4(String str, tl4 tl4Var, ta7 ta7Var) {
        this.d = new mq4(this, false);
        this.e = new mq4(this, true);
        this.f = new ys4((byte) 3);
        this.h = new AtomicMarkableReference(null, false);
        this.a = str;
        this.b = new it7(tl4Var);
        this.c = ta7Var;
    }
}
