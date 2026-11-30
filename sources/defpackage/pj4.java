package defpackage;

import android.content.SharedPreferences;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class pj4 {
    public final bd1 a;

    public pj4(bd1 bd1Var) {
        this.a = bd1Var;
    }

    public final void a() {
        bd1 bd1Var = this.a;
        Boolean bool = Boolean.TRUE;
        b73 b73Var = (b73) bd1Var.b;
        synchronized (b73Var) {
            b73Var.f = false;
            b73Var.g = bool;
            SharedPreferences.Editor edit = b73Var.a.edit();
            edit.putBoolean("firebase_crashlytics_collection_enabled", true);
            edit.apply();
            synchronized (b73Var.c) {
                boolean a = b73Var.a();
                boolean z = b73Var.e;
                if (a) {
                    if (!z) {
                        b73Var.d.trySetResult(null);
                        b73Var.e = true;
                    }
                } else if (z) {
                    b73Var.d = new TaskCompletionSource();
                    b73Var.e = false;
                }
            }
        }
    }

    public final void b(String str, String str2) {
        bd1 bd1Var = this.a;
        ((s03) ((wz6) bd1Var.n).b).a(new nv2(bd1Var, str, str2, (byte) 2));
    }
}
