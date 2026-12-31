package defpackage;

import android.content.SharedPreferences;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class uk4 {
    public final be1 a;

    public uk4(be1 be1Var) {
        this.a = be1Var;
    }

    public final void a() {
        be1 be1Var = this.a;
        Boolean bool = Boolean.TRUE;
        b73 b73Var = (b73) be1Var.b;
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
        be1 be1Var = this.a;
        ((p03) ((f17) be1Var.n).b).a(new ov2(be1Var, str, str2, (byte) 1));
    }
}
