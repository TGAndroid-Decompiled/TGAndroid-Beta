package defpackage;

import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;
public final class b13 {
    public static final fje c = new Object();
    public final n08 a;
    public final AtomicReference b = new AtomicReference(null);

    public b13(n08 n08Var) {
        this.a = n08Var;
        n08Var.a(new yv2(this, (byte) 2));
    }

    public final fje a() {
        b13 b13Var = (b13) this.b.get();
        if (b13Var == null) {
            return c;
        }
        return b13Var.a();
    }

    public final boolean b() {
        b13 b13Var = (b13) this.b.get();
        if (b13Var != null && b13Var.b()) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        b13 b13Var = (b13) this.b.get();
        if (b13Var != null && b13Var.c()) {
            return true;
        }
        return false;
    }

    public final void d(String str, long j, rb0 rb0Var) {
        String i = f10.i("Deferring native open session: ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", i, null);
        }
        this.a.a(new tt0(str, j, rb0Var, (byte) 1));
    }
}
