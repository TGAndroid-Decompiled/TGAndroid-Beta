package defpackage;

import android.content.SharedPreferences;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class fl4 {
    public final ae1 a;

    public fl4(ae1 ae1Var) {
        this.a = ae1Var;
    }

    public final void a() {
        ae1 ae1Var = this.a;
        Boolean bool = Boolean.TRUE;
        p83 p83Var = (p83) ae1Var.b;
        synchronized (p83Var) {
            p83Var.f = false;
            p83Var.g = bool;
            SharedPreferences.Editor edit = p83Var.a.edit();
            edit.putBoolean("firebase_crashlytics_collection_enabled", true);
            edit.apply();
            synchronized (p83Var.c) {
                boolean a = p83Var.a();
                boolean z = p83Var.e;
                if (a) {
                    if (!z) {
                        p83Var.d.trySetResult(null);
                        p83Var.e = true;
                    }
                } else if (z) {
                    p83Var.d = new TaskCompletionSource();
                    p83Var.e = false;
                }
            }
        }
    }

    public final void b(String str, String str2) {
        ae1 ae1Var = this.a;
        ((f23) ((p17) ae1Var.n).b).a(new ex2(ae1Var, str, str2, (byte) 1));
    }
}
