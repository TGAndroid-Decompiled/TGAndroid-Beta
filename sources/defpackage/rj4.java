package defpackage;

import android.content.SharedPreferences;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class rj4 {
    public final ae1 a;

    public rj4(ae1 ae1Var) {
        this.a = ae1Var;
    }

    public final void a() {
        ae1 ae1Var = this.a;
        Boolean bool = Boolean.TRUE;
        x73 x73Var = (x73) ae1Var.b;
        synchronized (x73Var) {
            x73Var.f = false;
            x73Var.g = bool;
            SharedPreferences.Editor edit = x73Var.a.edit();
            edit.putBoolean("firebase_crashlytics_collection_enabled", true);
            edit.apply();
            synchronized (x73Var.c) {
                boolean a = x73Var.a();
                boolean z = x73Var.e;
                if (a) {
                    if (!z) {
                        x73Var.d.trySetResult(null);
                        x73Var.e = true;
                    }
                } else if (z) {
                    x73Var.d = new TaskCompletionSource();
                    x73Var.e = false;
                }
            }
        }
    }

    public final void b(String str, String str2) {
        ae1 ae1Var = this.a;
        ((n13) ((oz6) ae1Var.n).b).a(new iw2(ae1Var, str, str2, (byte) 2));
    }
}
