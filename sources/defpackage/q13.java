package defpackage;

import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;
public final class q13 {
    public static final yle c = new Object();
    public final r28 a;
    public final AtomicReference b = new AtomicReference(null);

    public q13(r28 r28Var) {
        this.a = r28Var;
        r28Var.a(new ow2(this, (byte) 2));
    }

    public final yle a() {
        q13 q13Var = (q13) this.b.get();
        if (q13Var == null) {
            return c;
        }
        return q13Var.a();
    }

    public final boolean b() {
        q13 q13Var = (q13) this.b.get();
        if (q13Var != null && q13Var.b()) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        q13 q13Var = (q13) this.b.get();
        if (q13Var != null && q13Var.c()) {
            return true;
        }
        return false;
    }

    public final void d(String str, long j, xb0 xb0Var) {
        String j2 = o40.j("Deferring native open session: ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", j2, null);
        }
        this.a.a(new yt0(str, j, xb0Var, (byte) 1));
    }
}
