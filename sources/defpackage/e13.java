package defpackage;

import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;
public final class e13 {
    public static final rje c = new Object();
    public final h18 a;
    public final AtomicReference b = new AtomicReference(null);

    public e13(h18 h18Var) {
        this.a = h18Var;
        h18Var.a(new lv2(this, (byte) 3));
    }

    public final rje a() {
        e13 e13Var = (e13) this.b.get();
        if (e13Var == null) {
            return c;
        }
        return e13Var.a();
    }

    public final boolean b() {
        e13 e13Var = (e13) this.b.get();
        if (e13Var != null && e13Var.b()) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        e13 e13Var = (e13) this.b.get();
        if (e13Var != null && e13Var.c()) {
            return true;
        }
        return false;
    }

    public final void d(String str, long j, wb0 wb0Var) {
        String i = j10.i("Deferring native open session: ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", i, null);
        }
        this.a.a(new yt0(str, j, wb0Var, (byte) 1));
    }
}
