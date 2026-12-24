package defpackage;

import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;
public final class o13 {
    public static final gpe c = new Object();
    public final d48 a;
    public final AtomicReference b = new AtomicReference(null);

    public o13(d48 d48Var) {
        this.a = d48Var;
        d48Var.a(new uv2(this, (byte) 3));
    }

    public final gpe a() {
        o13 o13Var = (o13) this.b.get();
        if (o13Var == null) {
            return c;
        }
        return o13Var.a();
    }

    public final boolean b() {
        o13 o13Var = (o13) this.b.get();
        if (o13Var != null && o13Var.b()) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        o13 o13Var = (o13) this.b.get();
        if (o13Var != null && o13Var.c()) {
            return true;
        }
        return false;
    }

    public final void d(String str, long j, xb0 xb0Var) {
        String j2 = o40.j("Deferring native open session: ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", j2, null);
        }
        this.a.a(new ut0(str, j, xb0Var, (byte) 1));
    }
}
