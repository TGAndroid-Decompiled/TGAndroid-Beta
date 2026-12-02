package defpackage;

import android.content.SharedPreferences;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class fl4 {
    public final zd1 a;

    public fl4(zd1 zd1Var) {
        this.a = zd1Var;
    }

    public final void a() {
        zd1 zd1Var = this.a;
        Boolean bool = Boolean.TRUE;
        o83 o83Var = (o83) zd1Var.b;
        synchronized (o83Var) {
            o83Var.f = false;
            o83Var.g = bool;
            SharedPreferences.Editor edit = o83Var.a.edit();
            edit.putBoolean("firebase_crashlytics_collection_enabled", true);
            edit.apply();
            synchronized (o83Var.c) {
                boolean a = o83Var.a();
                boolean z = o83Var.e;
                if (a) {
                    if (!z) {
                        o83Var.d.trySetResult(null);
                        o83Var.e = true;
                    }
                } else if (z) {
                    o83Var.d = new TaskCompletionSource();
                    o83Var.e = false;
                }
            }
        }
    }

    public final void b(String str, String str2) {
        zd1 zd1Var = this.a;
        ((e23) ((o17) zd1Var.n).b).a(new dx2(zd1Var, str, str2, (byte) 1));
    }
}
