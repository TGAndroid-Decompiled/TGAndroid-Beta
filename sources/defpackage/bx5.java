package defpackage;

import android.os.SystemClock;
import org.telegram.ui.Components.r;
public final class bx5 implements Runnable {
    public final byte a;
    public final r b;

    public bx5(r rVar, byte b) {
        this.a = b;
        this.b = rVar;
    }

    @Override
    public final void run() {
        fy9 fy9Var;
        byte b = this.a;
        r rVar = this.b;
        switch (b) {
            case 0:
                fy9 fy9Var2 = rVar.S;
                if (fy9Var2 != null && fy9Var2.a == 3) {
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
                gy9 gy9Var = rVar.Q;
                if (gy9Var != null && (fy9Var = rVar.S) != null) {
                    if (fy9Var.a == 3) {
                        rVar.r();
                        return;
                    } else if (fy9Var.e) {
                        gy9Var.p();
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
