package defpackage;

import android.content.SharedPreferences;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class ij4 {
    public final bd1 a;

    public ij4(bd1 bd1Var) {
        this.a = bd1Var;
    }

    public final void a() {
        bd1 bd1Var = this.a;
        Boolean bool = Boolean.TRUE;
        y63 y63Var = (y63) bd1Var.b;
        synchronized (y63Var) {
            y63Var.f = false;
            y63Var.g = bool;
            SharedPreferences.Editor edit = y63Var.a.edit();
            edit.putBoolean("firebase_crashlytics_collection_enabled", true);
            edit.apply();
            synchronized (y63Var.c) {
                boolean a = y63Var.a();
                boolean z = y63Var.e;
                if (a) {
                    if (!z) {
                        y63Var.d.trySetResult(null);
                        y63Var.e = true;
                    }
                } else if (z) {
                    y63Var.d = new TaskCompletionSource();
                    y63Var.e = false;
                }
            }
        }
    }

    public final void b(String str, String str2) {
        bd1 bd1Var = this.a;
        ((r03) ((vy6) bd1Var.n).b).a(new lv2(bd1Var, str, str2, (byte) 2));
    }
}
