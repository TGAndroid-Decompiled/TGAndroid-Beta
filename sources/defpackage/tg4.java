package defpackage;

import org.telegram.utils.twidget.z;
public final class tg4 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Object e;

    public tg4(Object obj, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    @Override
    public final void run() {
        f5d f5dVar;
        k5d k5dVar;
        switch (this.a) {
            case 0:
                ug4 ug4Var = (ug4) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                boolean z3 = this.d;
                if (z) {
                    xg4 xg4Var = ug4Var.K;
                    xg4Var.a = true;
                    xg4Var.b = true;
                }
                if (z2) {
                    ug4Var.y = true;
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (z3 || Math.abs(ug4Var.b0 - currentTimeMillis) > 30) {
                    ug4Var.b0 = currentTimeMillis;
                    ug4Var.e0.run();
                    return;
                }
                return;
            default:
                z zVar = (z) this.e;
                boolean z4 = this.b;
                boolean z5 = this.c;
                boolean z6 = this.d;
                if (!zVar.A && (f5dVar = zVar.R) != null && (k5dVar = f5dVar.g) != null && k5dVar.w && !k5dVar.x) {
                    k5dVar.l(z4, z5, z6);
                    return;
                }
                return;
        }
    }
}
