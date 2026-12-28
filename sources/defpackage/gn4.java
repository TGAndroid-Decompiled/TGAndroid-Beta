package defpackage;

import android.content.SharedPreferences;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class gn4 {
    public final pe1 a;

    public gn4(pe1 pe1Var) {
        this.a = pe1Var;
    }

    public final void a() {
        pe1 pe1Var = this.a;
        Boolean bool = Boolean.TRUE;
        p83 p83Var = (p83) pe1Var.b;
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
        pe1 pe1Var = this.a;
        ((d23) ((w37) pe1Var.n).b).a(new u03(pe1Var, str, str2, (byte) 0));
    }
}
