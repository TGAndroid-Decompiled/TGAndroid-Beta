package defpackage;

import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;
public final class f03 {
    public static final dee c = new Object();
    public final fw7 a;
    public final AtomicReference b = new AtomicReference(null);

    public f03(fw7 fw7Var) {
        this.a = fw7Var;
        fw7Var.a(new uh2(this, (byte) 5));
    }

    public final dee a() {
        f03 f03Var = (f03) this.b.get();
        if (f03Var == null) {
            return c;
        }
        return f03Var.a();
    }

    public final boolean b() {
        f03 f03Var = (f03) this.b.get();
        if (f03Var != null && f03Var.b()) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        f03 f03Var = (f03) this.b.get();
        if (f03Var != null && f03Var.c()) {
            return true;
        }
        return false;
    }

    public final void d(String str, long j, ob0 ob0Var) {
        String i = b10.i("Deferring native open session: ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", i, null);
        }
        this.a.a(new qt0(str, j, ob0Var, (byte) 1));
    }
}
