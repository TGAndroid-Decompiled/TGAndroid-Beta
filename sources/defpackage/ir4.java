package defpackage;

import android.content.SharedPreferences;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class ir4 {
    public final cg1 a;

    public ir4(cg1 cg1Var) {
        this.a = cg1Var;
    }

    public final void a() {
        cg1 cg1Var = this.a;
        Boolean bool = Boolean.TRUE;
        sb3 sb3Var = (sb3) cg1Var.b;
        synchronized (sb3Var) {
            sb3Var.f = false;
            sb3Var.g = bool;
            SharedPreferences.Editor edit = sb3Var.a.edit();
            edit.putBoolean("firebase_crashlytics_collection_enabled", true);
            edit.apply();
            synchronized (sb3Var.c) {
                boolean a = sb3Var.a();
                boolean z = sb3Var.e;
                if (a) {
                    if (!z) {
                        sb3Var.d.trySetResult(null);
                        sb3Var.e = true;
                    }
                } else if (z) {
                    sb3Var.d = new TaskCompletionSource();
                    sb3Var.e = false;
                }
            }
        }
    }

    public final void b(String str, String str2) {
        cg1 cg1Var = this.a;
        ((e53) ((ma7) cg1Var.n).b).a(new v33(cg1Var, str, str2, (byte) 0));
    }
}
