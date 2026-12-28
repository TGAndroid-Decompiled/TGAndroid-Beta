package defpackage;

import org.telegram.utils.twidget.z;
public final class kk4 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Object e;

    public kk4(Object obj, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    @Override
    public final void run() {
        lyf lyfVar;
        qyf qyfVar;
        switch (this.a) {
            case 0:
                lk4 lk4Var = (lk4) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                boolean z3 = this.d;
                if (z) {
                    pk4 pk4Var = lk4Var.N;
                    pk4Var.a = true;
                    pk4Var.b = true;
                }
                if (z2) {
                    lk4Var.y = true;
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (z3 || Math.abs(lk4Var.e0 - currentTimeMillis) > 30) {
                    lk4Var.e0 = currentTimeMillis;
                    lk4Var.h0.run();
                    return;
                }
                return;
            default:
                z zVar = (z) this.e;
                boolean z4 = this.b;
                boolean z5 = this.c;
                boolean z6 = this.d;
                if (!zVar.A && (lyfVar = zVar.R) != null && (qyfVar = lyfVar.g) != null && qyfVar.w && !qyfVar.x) {
                    qyfVar.l(z4, z5, z6);
                    return;
                }
                return;
        }
    }
}
