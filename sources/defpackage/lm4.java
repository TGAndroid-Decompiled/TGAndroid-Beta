package defpackage;

import android.content.SharedPreferences;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class lm4 {
    public final ne1 a;

    public lm4(ne1 ne1Var) {
        this.a = ne1Var;
    }

    public final void a() {
        ne1 ne1Var = this.a;
        Boolean bool = Boolean.TRUE;
        k93 k93Var = (k93) ne1Var.b;
        synchronized (k93Var) {
            k93Var.f = false;
            k93Var.g = bool;
            SharedPreferences.Editor edit = k93Var.a.edit();
            edit.putBoolean("firebase_crashlytics_collection_enabled", true);
            edit.apply();
            synchronized (k93Var.c) {
                boolean a = k93Var.a();
                boolean z = k93Var.e;
                if (a) {
                    if (!z) {
                        k93Var.d.trySetResult(null);
                        k93Var.e = true;
                    }
                } else if (z) {
                    k93Var.d = new TaskCompletionSource();
                    k93Var.e = false;
                }
            }
        }
    }

    public final void b(String str, String str2) {
        ne1 ne1Var = this.a;
        ((y23) ((v37) ne1Var.n).b).a(new ip1(ne1Var, str, str2, (byte) 29));
    }
}
