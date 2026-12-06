package defpackage;

import android.os.SystemClock;
import org.telegram.ui.Components.r;
public final class av5 implements Runnable {
    public final byte a;
    public final r b;

    public av5(r rVar, byte b) {
        this.a = b;
        this.b = rVar;
    }

    @Override
    public final void run() {
        iw9 iw9Var;
        byte b = this.a;
        r rVar = this.b;
        switch (b) {
            case 0:
                iw9 iw9Var2 = rVar.S;
                if (iw9Var2 != null && iw9Var2.a == 3) {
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
                jw9 jw9Var = rVar.Q;
                if (jw9Var != null && (iw9Var = rVar.S) != null) {
                    if (iw9Var.a == 3) {
                        rVar.r();
                        return;
                    } else if (iw9Var.e) {
                        jw9Var.p();
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
