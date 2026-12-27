package defpackage;

import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;
public final class q33 {
    public static final wph c = new wph((byte) 16);
    public final ma8 a;
    public final AtomicReference b = new AtomicReference(null);

    public q33(ma8 ma8Var) {
        this.a = ma8Var;
        ma8Var.a(new oq2(this, (byte) 4));
    }

    public final wph a() {
        q33 q33Var = (q33) this.b.get();
        if (q33Var == null) {
            return c;
        }
        return q33Var.a();
    }

    public final boolean b() {
        q33 q33Var = (q33) this.b.get();
        if (q33Var != null && q33Var.b()) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        q33 q33Var = (q33) this.b.get();
        if (q33Var != null && q33Var.c()) {
            return true;
        }
        return false;
    }

    public final void d(String str, long j, gd0 gd0Var) {
        String i = w50.i("Deferring native open session: ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", i, null);
        }
        this.a.a(new hv0(str, j, gd0Var, (byte) 1));
    }
}
