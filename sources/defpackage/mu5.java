package defpackage;

import android.os.SystemClock;
import org.telegram.ui.Components.r;
public final class mu5 implements Runnable {
    public final byte a;
    public final r b;

    public mu5(r rVar, byte b) {
        this.a = b;
        this.b = rVar;
    }

    @Override
    public final void run() {
        su9 su9Var;
        byte b = this.a;
        r rVar = this.b;
        switch (b) {
            case 0:
                su9 su9Var2 = rVar.S;
                if (su9Var2 != null && su9Var2.a == 3) {
                    long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    long j = rVar.I0;
                    if (j == 0 || elapsedRealtimeNanos - j >= 70000000) {
                        rVar.B();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                int i = r.N0;
                rVar.k();
                return;
            default:
                int i2 = r.N0;
                tu9 tu9Var = rVar.Q;
                if (tu9Var != null && (su9Var = rVar.S) != null) {
                    if (su9Var.a == 3) {
                        rVar.r();
                        return;
                    } else if (su9Var.e) {
                        tu9Var.p();
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
