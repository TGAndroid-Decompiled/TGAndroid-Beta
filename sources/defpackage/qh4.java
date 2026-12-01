package defpackage;

import org.telegram.utils.twidget.z;
public final class qh4 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Object e;

    public qh4(Object obj, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    @Override
    public final void run() {
        j6d j6dVar;
        o6d o6dVar;
        switch (this.a) {
            case 0:
                rh4 rh4Var = (rh4) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                boolean z3 = this.d;
                if (z) {
                    vh4 vh4Var = rh4Var.K;
                    vh4Var.a = true;
                    vh4Var.b = true;
                }
                if (z2) {
                    rh4Var.y = true;
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (z3 || Math.abs(rh4Var.b0 - currentTimeMillis) > 30) {
                    rh4Var.b0 = currentTimeMillis;
                    rh4Var.e0.run();
                    return;
                }
                return;
            default:
                z zVar = (z) this.e;
                boolean z4 = this.b;
                boolean z5 = this.c;
                boolean z6 = this.d;
                if (!zVar.A && (j6dVar = zVar.R) != null && (o6dVar = j6dVar.g) != null && o6dVar.w && !o6dVar.x) {
                    o6dVar.l(z4, z5, z6);
                    return;
                }
                return;
        }
    }
}
