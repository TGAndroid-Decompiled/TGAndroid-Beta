package defpackage;

import android.os.SystemClock;
import org.telegram.ui.Components.r;
public final class ox5 implements Runnable {
    public final byte a;
    public final r b;

    public ox5(r rVar, byte b) {
        this.a = b;
        this.b = rVar;
    }

    @Override
    public final void run() {
        b0a b0aVar;
        byte b = this.a;
        r rVar = this.b;
        switch (b) {
            case 0:
                b0a b0aVar2 = rVar.S;
                if (b0aVar2 != null && b0aVar2.a == 3) {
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
                c0a c0aVar = rVar.Q;
                if (c0aVar != null && (b0aVar = rVar.S) != null) {
                    if (b0aVar.a == 3) {
                        rVar.r();
                        return;
                    } else if (b0aVar.e) {
                        c0aVar.p();
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
