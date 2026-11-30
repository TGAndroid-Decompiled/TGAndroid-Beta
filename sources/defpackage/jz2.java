package defpackage;

import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;
public final class jz2 {
    public static final pde c = new Object();
    public final wv7 a;
    public final AtomicReference b = new AtomicReference(null);

    public jz2(wv7 wv7Var) {
        this.a = wv7Var;
        wv7Var.a(new qt2(this, (byte) 3));
    }

    public final pde a() {
        jz2 jz2Var = (jz2) this.b.get();
        if (jz2Var == null) {
            return c;
        }
        return jz2Var.a();
    }

    public final boolean b() {
        jz2 jz2Var = (jz2) this.b.get();
        if (jz2Var != null && jz2Var.b()) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        jz2 jz2Var = (jz2) this.b.get();
        if (jz2Var != null && jz2Var.c()) {
            return true;
        }
        return false;
    }

    public final void d(String str, long j, oa0 oa0Var) {
        String i = b00.i("Deferring native open session: ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", i, null);
        }
        this.a.a(new ps0(str, j, oa0Var, (byte) 1));
    }
}
