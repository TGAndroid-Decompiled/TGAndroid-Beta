package defpackage;

import android.os.SystemClock;
import org.telegram.ui.Components.r;
public final class ew5 implements Runnable {
    public final byte a;
    public final r b;

    public ew5(r rVar, byte b) {
        this.a = b;
        this.b = rVar;
    }

    @Override
    public final void run() {
        ex9 ex9Var;
        byte b = this.a;
        r rVar = this.b;
        switch (b) {
            case 0:
                ex9 ex9Var2 = rVar.S;
                if (ex9Var2 != null && ex9Var2.a == 3) {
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
                fx9 fx9Var = rVar.Q;
                if (fx9Var != null && (ex9Var = rVar.S) != null) {
                    if (ex9Var.a == 3) {
                        rVar.r();
                        return;
                    } else if (ex9Var.e) {
                        fx9Var.p();
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
