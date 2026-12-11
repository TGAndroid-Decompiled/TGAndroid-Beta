package defpackage;

import android.content.SharedPreferences;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class vl4 {
    public final je1 a;

    public vl4(je1 je1Var) {
        this.a = je1Var;
    }

    public final void a() {
        je1 je1Var = this.a;
        Boolean bool = Boolean.TRUE;
        w83 w83Var = (w83) je1Var.b;
        synchronized (w83Var) {
            w83Var.f = false;
            w83Var.g = bool;
            SharedPreferences.Editor edit = w83Var.a.edit();
            edit.putBoolean("firebase_crashlytics_collection_enabled", true);
            edit.apply();
            synchronized (w83Var.c) {
                boolean a = w83Var.a();
                boolean z = w83Var.e;
                if (a) {
                    if (!z) {
                        w83Var.d.trySetResult(null);
                        w83Var.e = true;
                    }
                } else if (z) {
                    w83Var.d = new TaskCompletionSource();
                    w83Var.e = false;
                }
            }
        }
    }

    public final void b(String str, String str2) {
        je1 je1Var = this.a;
        ((m23) ((x27) je1Var.n).b).a(new d13(je1Var, str, str2, (byte) 0));
    }
}
