package defpackage;

import android.content.SharedPreferences;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class br4 {
    public final yf1 a;

    public br4(yf1 yf1Var) {
        this.a = yf1Var;
    }

    public final void a() {
        yf1 yf1Var = this.a;
        Boolean bool = Boolean.TRUE;
        mb3 mb3Var = (mb3) yf1Var.b;
        synchronized (mb3Var) {
            mb3Var.f = false;
            mb3Var.g = bool;
            SharedPreferences.Editor edit = mb3Var.a.edit();
            edit.putBoolean("firebase_crashlytics_collection_enabled", true);
            edit.apply();
            synchronized (mb3Var.c) {
                boolean a = mb3Var.a();
                boolean z = mb3Var.e;
                if (a) {
                    if (!z) {
                        mb3Var.d.trySetResult(null);
                        mb3Var.e = true;
                    }
                } else if (z) {
                    mb3Var.d = new TaskCompletionSource();
                    mb3Var.e = false;
                }
            }
        }
    }

    public final void b(String str, String str2) {
        yf1 yf1Var = this.a;
        ((y43) ((ta7) yf1Var.n).b).a(new p33(yf1Var, str, str2, (byte) 0));
    }
}
