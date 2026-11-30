package defpackage;

import android.os.SystemClock;
import org.telegram.ui.Components.r;
public final class rr5 implements Runnable {
    public final byte a;
    public final r b;

    public rr5(r rVar, byte b) {
        this.a = b;
        this.b = rVar;
    }

    @Override
    public final void run() {
        sr9 sr9Var;
        byte b = this.a;
        r rVar = this.b;
        switch (b) {
            case 0:
                sr9 sr9Var2 = rVar.S;
                if (sr9Var2 != null && sr9Var2.a == 3) {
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
                tr9 tr9Var = rVar.Q;
                if (tr9Var != null && (sr9Var = rVar.S) != null) {
                    if (sr9Var.a == 3) {
                        rVar.r();
                        return;
                    } else if (sr9Var.e) {
                        tr9Var.p();
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
