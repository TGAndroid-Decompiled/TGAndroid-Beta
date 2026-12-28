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
public final class ai4 implements l59 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object h;

    public ai4(Set set, bu buVar, String str, String str2, psa psaVar) {
        Set unmodifiableSet;
        if (set == null) {
            unmodifiableSet = Collections.EMPTY_SET;
        } else {
            unmodifiableSet = DesugarCollections.unmodifiableSet(set);
        }
        this.b = unmodifiableSet;
        bu buVar2 = buVar == null ? Collections.EMPTY_MAP : buVar;
        this.d = buVar2;
        this.a = str;
        this.e = str2;
        this.f = psaVar == null ? psa.a : psaVar;
        HashSet hashSet = new HashSet(unmodifiableSet);
        Iterator it = buVar2.values().iterator();
        if (!it.hasNext()) {
            this.c = DesugarCollections.unmodifiableSet(hashSet);
            return;
        }
        throw ss6.l(it);
    }

    public static synchronized void c(File file) {
        synchronized (ai4.class) {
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
    public final Object mo6get() {
        return new mra((hja) ((l59) this.a).mo6get(), (fia) ((l59) this.b).mo6get(), (eia) ((l59) this.c).mo6get(), (tme) ((l59) this.d).mo6get(), (o93) ((l59) this.e).mo6get(), (ww8) ((l59) this.f).mo6get(), (hz2) ((yd3) this.h).b);
    }

    public ai4(String str, ai4 ai4Var, w37 w37Var) {
        this.d = new sm4(this, false);
        this.e = new sm4(this, true);
        this.f = new kj2((byte) 3);
        this.h = new AtomicMarkableReference(null, false);
        this.a = str;
        this.b = new fm7(ai4Var);
        this.c = w37Var;
    }
}
