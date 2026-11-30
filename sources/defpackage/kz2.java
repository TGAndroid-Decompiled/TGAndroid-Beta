package defpackage;

import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;
public final class kz2 {
    public static final jfe c = new Object();
    public final dx7 a;
    public final AtomicReference b = new AtomicReference(null);

    public kz2(dx7 dx7Var) {
        this.a = dx7Var;
        dx7Var.a(new hu2(this, (byte) 2));
    }

    public final jfe a() {
        kz2 kz2Var = (kz2) this.b.get();
        if (kz2Var == null) {
            return c;
        }
        return kz2Var.a();
    }

    public final boolean b() {
        kz2 kz2Var = (kz2) this.b.get();
        if (kz2Var != null && kz2Var.b()) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        kz2 kz2Var = (kz2) this.b.get();
        if (kz2Var != null && kz2Var.c()) {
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
