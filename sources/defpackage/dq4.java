package defpackage;

import android.content.SharedPreferences;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class dq4 {
    public final ef1 a;

    public dq4(ef1 ef1Var) {
        this.a = ef1Var;
    }

    public final void a() {
        ef1 ef1Var = this.a;
        Boolean bool = Boolean.TRUE;
        qa3 qa3Var = (qa3) ef1Var.b;
        synchronized (qa3Var) {
            qa3Var.f = false;
            qa3Var.g = bool;
            SharedPreferences.Editor edit = qa3Var.a.edit();
            edit.putBoolean("firebase_crashlytics_collection_enabled", true);
            edit.apply();
            synchronized (qa3Var.c) {
                boolean a = qa3Var.a();
                boolean z = qa3Var.e;
                if (a) {
                    if (!z) {
                        qa3Var.d.trySetResult(null);
                        qa3Var.e = true;
                    }
                } else if (z) {
                    qa3Var.d = new TaskCompletionSource();
                    qa3Var.e = false;
                }
            }
        }
    }

    public final void b(String str, String str2) {
        ef1 ef1Var = this.a;
        ((d43) ((p97) ef1Var.n).b).a(new hq1(ef1Var, str, str2, (byte) 29));
    }
}
