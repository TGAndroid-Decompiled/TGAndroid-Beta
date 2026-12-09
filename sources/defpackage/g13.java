package defpackage;

import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;
public final class g13 {
    public static final yje c = new Object();
    public final s18 a;
    public final AtomicReference b = new AtomicReference(null);

    public g13(s18 s18Var) {
        this.a = s18Var;
        s18Var.a(new nv2(this, (byte) 3));
    }

    public final yje a() {
        g13 g13Var = (g13) this.b.get();
        if (g13Var == null) {
            return c;
        }
        return g13Var.a();
    }

    public final boolean b() {
        g13 g13Var = (g13) this.b.get();
        if (g13Var != null && g13Var.b()) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        g13 g13Var = (g13) this.b.get();
        if (g13Var != null && g13Var.c()) {
            return true;
        }
        return false;
    }

    public final void d(String str, long j, wb0 wb0Var) {
        String i = k10.i("Deferring native open session: ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", i, null);
        }
        this.a.a(new yt0(str, j, wb0Var, (byte) 1));
    }
}
