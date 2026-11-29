package defpackage;

import android.os.SystemClock;
import org.telegram.ui.Components.r;
public final class ms5 implements Runnable {
    public final byte a;
    public final r b;

    public ms5(r rVar, byte b) {
        this.a = b;
        this.b = rVar;
    }

    @Override
    public final void run() {
        as9 as9Var;
        byte b = this.a;
        r rVar = this.b;
        switch (b) {
            case 0:
                as9 as9Var2 = rVar.S;
                if (as9Var2 != null && as9Var2.a == 3) {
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
                bs9 bs9Var = rVar.Q;
                if (bs9Var != null && (as9Var = rVar.S) != null) {
                    if (as9Var.a == 3) {
                        rVar.r();
                        return;
                    } else if (as9Var.e) {
                        bs9Var.p();
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
