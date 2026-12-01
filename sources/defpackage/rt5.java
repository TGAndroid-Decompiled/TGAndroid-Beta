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
        cu9 cu9Var;
        byte b = this.a;
        r rVar = this.b;
        switch (b) {
            case 0:
                cu9 cu9Var2 = rVar.S;
                if (cu9Var2 != null && cu9Var2.a == 3) {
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
                du9 du9Var = rVar.Q;
                if (du9Var != null && (cu9Var = rVar.S) != null) {
                    if (cu9Var.a == 3) {
                        rVar.r();
                        return;
                    } else if (cu9Var.e) {
                        du9Var.p();
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
