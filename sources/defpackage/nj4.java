package defpackage;

import org.telegram.utils.twidget.z;
public final class nj4 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Object e;

    public nj4(Object obj, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    @Override
    public final void run() {
        ffd ffdVar;
        kfd kfdVar;
        switch (this.a) {
            case 0:
                oj4 oj4Var = (oj4) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                boolean z3 = this.d;
                if (z) {
                    rj4 rj4Var = oj4Var.K;
                    rj4Var.a = true;
                    rj4Var.b = true;
                }
                if (z2) {
                    oj4Var.y = true;
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (z3 || Math.abs(oj4Var.b0 - currentTimeMillis) > 30) {
                    oj4Var.b0 = currentTimeMillis;
                    oj4Var.e0.run();
                    return;
                }
                return;
            default:
                z zVar = (z) this.e;
                boolean z4 = this.b;
                boolean z5 = this.c;
                boolean z6 = this.d;
                if (!zVar.A && (ffdVar = zVar.R) != null && (kfdVar = ffdVar.g) != null && kfdVar.w && !kfdVar.x) {
                    kfdVar.l(z4, z5, z6);
                    return;
                }
                return;
        }
    }
}
