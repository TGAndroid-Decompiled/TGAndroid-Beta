package defpackage;

import org.telegram.utils.twidget.z;
public final class ph4 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Object e;

    public ph4(Object obj, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    @Override
    public final void run() {
        g6d g6dVar;
        l6d l6dVar;
        switch (this.a) {
            case 0:
                qh4 qh4Var = (qh4) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                boolean z3 = this.d;
                if (z) {
                    uh4 uh4Var = qh4Var.K;
                    uh4Var.a = true;
                    uh4Var.b = true;
                }
                if (z2) {
                    qh4Var.y = true;
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (z3 || Math.abs(qh4Var.b0 - currentTimeMillis) > 30) {
                    qh4Var.b0 = currentTimeMillis;
                    qh4Var.e0.run();
                    return;
                }
                return;
            default:
                z zVar = (z) this.e;
                boolean z4 = this.b;
                boolean z5 = this.c;
                boolean z6 = this.d;
                if (!zVar.A && (g6dVar = zVar.R) != null && (l6dVar = g6dVar.g) != null && l6dVar.w && !l6dVar.x) {
                    l6dVar.l(z4, z5, z6);
                    return;
                }
                return;
        }
    }
}
