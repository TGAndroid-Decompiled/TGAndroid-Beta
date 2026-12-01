package defpackage;

import android.os.SystemClock;
import org.telegram.ui.Components.r;
public final class rt5 implements Runnable {
    public final byte a;
    public final r b;

    public rt5(r rVar, byte b) {
        this.a = b;
        this.b = rVar;
    }

    @Override
    public final void run() {
        yt9 yt9Var;
        byte b = this.a;
        r rVar = this.b;
        switch (b) {
            case 0:
                yt9 yt9Var2 = rVar.S;
                if (yt9Var2 != null && yt9Var2.a == 3) {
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
                zt9 zt9Var = rVar.Q;
                if (zt9Var != null && (yt9Var = rVar.S) != null) {
                    if (yt9Var.a == 3) {
                        rVar.r();
                        return;
                    } else if (yt9Var.e) {
                        zt9Var.p();
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
