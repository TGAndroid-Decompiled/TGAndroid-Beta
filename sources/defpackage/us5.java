package defpackage;

import android.os.SystemClock;
import org.telegram.ui.Components.r;
public final class us5 implements Runnable {
    public final byte a;
    public final r b;

    public us5(r rVar, byte b) {
        this.a = b;
        this.b = rVar;
    }

    @Override
    public final void run() {
        zs9 zs9Var;
        byte b = this.a;
        r rVar = this.b;
        switch (b) {
            case 0:
                zs9 zs9Var2 = rVar.S;
                if (zs9Var2 != null && zs9Var2.a == 3) {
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
                at9 at9Var = rVar.Q;
                if (at9Var != null && (zs9Var = rVar.S) != null) {
                    if (zs9Var.a == 3) {
                        rVar.r();
                        return;
                    } else if (zs9Var.e) {
                        at9Var.p();
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
