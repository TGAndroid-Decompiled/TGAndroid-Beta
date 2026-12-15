package defpackage;

import org.telegram.utils.twidget.z;
public final class rj4 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Object e;

    public rj4(Object obj, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    @Override
    public final void run() {
        vbd vbdVar;
        acd acdVar;
        switch (this.a) {
            case 0:
                sj4 sj4Var = (sj4) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                boolean z3 = this.d;
                if (z) {
                    vj4 vj4Var = sj4Var.K;
                    vj4Var.a = true;
                    vj4Var.b = true;
                }
                if (z2) {
                    sj4Var.y = true;
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (z3 || Math.abs(sj4Var.b0 - currentTimeMillis) > 30) {
                    sj4Var.b0 = currentTimeMillis;
                    sj4Var.e0.run();
                    return;
                }
                return;
            default:
                z zVar = (z) this.e;
                boolean z4 = this.b;
                boolean z5 = this.c;
                boolean z6 = this.d;
                if (!zVar.A && (vbdVar = zVar.R) != null && (acdVar = vbdVar.g) != null && acdVar.w && !acdVar.x) {
                    acdVar.l(z4, z5, z6);
                    return;
                }
                return;
        }
    }
}
