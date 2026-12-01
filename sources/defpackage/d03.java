package defpackage;

import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;
public final class d03 {
    public static final jge c = new Object();
    public final ey7 a;
    public final AtomicReference b = new AtomicReference(null);

    public d03(ey7 ey7Var) {
        this.a = ey7Var;
        ey7Var.a(new ku2(this, (byte) 3));
    }

    public final jge a() {
        d03 d03Var = (d03) this.b.get();
        if (d03Var == null) {
            return c;
        }
        return d03Var.a();
    }

    public final boolean b() {
        d03 d03Var = (d03) this.b.get();
        if (d03Var != null && d03Var.b()) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        d03 d03Var = (d03) this.b.get();
        if (d03Var != null && d03Var.c()) {
            return true;
        }
        return false;
    }

    public final void d(String str, long j, ya0 ya0Var) {
        String i = m00.i("Deferring native open session: ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", i, null);
        }
        this.a.a(new bt0(str, j, ya0Var, (byte) 1));
    }
}
