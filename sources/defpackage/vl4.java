package defpackage;

import android.content.SharedPreferences;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class vl4 {
    public final ke1 a;

    public vl4(ke1 ke1Var) {
        this.a = ke1Var;
    }

    public final void a() {
        ke1 ke1Var = this.a;
        Boolean bool = Boolean.TRUE;
        y83 y83Var = (y83) ke1Var.b;
        synchronized (y83Var) {
            y83Var.f = false;
            y83Var.g = bool;
            SharedPreferences.Editor edit = y83Var.a.edit();
            edit.putBoolean("firebase_crashlytics_collection_enabled", true);
            edit.apply();
            synchronized (y83Var.c) {
                boolean a = y83Var.a();
                boolean z = y83Var.e;
                if (a) {
                    if (!z) {
                        y83Var.d.trySetResult(null);
                        y83Var.e = true;
                    }
                } else if (z) {
                    y83Var.d = new TaskCompletionSource();
                    y83Var.e = false;
                }
            }
        }
    }

    public final void b(String str, String str2) {
        ke1 ke1Var = this.a;
        ((o23) ((j37) ke1Var.n).b).a(new nx2(ke1Var, str, str2, (byte) 1));
    }
}
