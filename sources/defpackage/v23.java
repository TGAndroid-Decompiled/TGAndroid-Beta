package defpackage;

import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;
public final class v23 {
    public static final e4g c = new e4g((byte) 16);
    public final b98 a;
    public final AtomicReference b = new AtomicReference(null);

    public v23(b98 b98Var) {
        this.a = b98Var;
        b98Var.a(new lz2(this, (byte) 1));
    }

    public final e4g a() {
        v23 v23Var = (v23) this.b.get();
        if (v23Var == null) {
            return c;
        }
        return v23Var.a();
    }

    public final boolean b() {
        v23 v23Var = (v23) this.b.get();
        if (v23Var != null && v23Var.b()) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        v23 v23Var = (v23) this.b.get();
        if (v23Var != null && v23Var.c()) {
            return true;
        }
        return false;
    }

    public final void d(String str, long j, ic0 ic0Var) {
        String i = y40.i("Deferring native open session: ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", i, null);
        }
        this.a.a(new mu0(str, j, ic0Var, (byte) 1));
    }
}
