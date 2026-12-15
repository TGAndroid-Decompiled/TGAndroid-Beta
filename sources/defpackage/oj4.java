package defpackage;

import org.telegram.utils.twidget.z;
public final class oj4 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Object e;

    public oj4(Object obj, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    @Override
    public final void run() {
        kbd kbdVar;
        pbd pbdVar;
        switch (this.a) {
            case 0:
                pj4 pj4Var = (pj4) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                boolean z3 = this.d;
                if (z) {
                    sj4 sj4Var = pj4Var.K;
                    sj4Var.a = true;
                    sj4Var.b = true;
                }
                if (z2) {
                    pj4Var.y = true;
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (z3 || Math.abs(pj4Var.b0 - currentTimeMillis) > 30) {
                    pj4Var.b0 = currentTimeMillis;
                    pj4Var.e0.run();
                    return;
                }
                return;
            default:
                z zVar = (z) this.e;
                boolean z4 = this.b;
                boolean z5 = this.c;
                boolean z6 = this.d;
                if (!zVar.A && (kbdVar = zVar.R) != null && (pbdVar = kbdVar.g) != null && pbdVar.w && !pbdVar.x) {
                    pbdVar.l(z4, z5, z6);
                    return;
                }
                return;
        }
    }
}
