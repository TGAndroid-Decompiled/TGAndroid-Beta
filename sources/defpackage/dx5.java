package defpackage;

import android.os.SystemClock;
import org.telegram.ui.Components.r;
public final class dx5 implements Runnable {
    public final byte a;
    public final r b;

    public dx5(r rVar, byte b) {
        this.a = b;
        this.b = rVar;
    }

    @Override
    public final void run() {
        hy9 hy9Var;
        byte b = this.a;
        r rVar = this.b;
        switch (b) {
            case 0:
                hy9 hy9Var2 = rVar.S;
                if (hy9Var2 != null && hy9Var2.a == 3) {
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
                iy9 iy9Var = rVar.Q;
                if (iy9Var != null && (hy9Var = rVar.S) != null) {
                    if (hy9Var.a == 3) {
                        rVar.r();
                        return;
                    } else if (hy9Var.e) {
                        iy9Var.p();
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
