package defpackage;

import org.telegram.utils.twidget.z;
public final class qj4 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Object e;

    public qj4(Object obj, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    @Override
    public final void run() {
        tbd tbdVar;
        ybd ybdVar;
        switch (this.a) {
            case 0:
                rj4 rj4Var = (rj4) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                boolean z3 = this.d;
                if (z) {
                    uj4 uj4Var = rj4Var.K;
                    uj4Var.a = true;
                    uj4Var.b = true;
                }
                if (z2) {
                    rj4Var.y = true;
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (z3 || Math.abs(rj4Var.b0 - currentTimeMillis) > 30) {
                    rj4Var.b0 = currentTimeMillis;
                    rj4Var.e0.run();
                    return;
                }
                return;
            default:
                z zVar = (z) this.e;
                boolean z4 = this.b;
                boolean z5 = this.c;
                boolean z6 = this.d;
                if (!zVar.A && (tbdVar = zVar.R) != null && (ybdVar = tbdVar.g) != null && ybdVar.w && !ybdVar.x) {
                    ybdVar.l(z4, z5, z6);
                    return;
                }
                return;
        }
    }
}
