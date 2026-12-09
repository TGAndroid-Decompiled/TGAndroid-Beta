package defpackage;

import org.telegram.utils.twidget.z;
public final class cj4 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Object e;

    public cj4(Object obj, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    @Override
    public final void run() {
        y9d y9dVar;
        dad dadVar;
        switch (this.a) {
            case 0:
                dj4 dj4Var = (dj4) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                boolean z3 = this.d;
                if (z) {
                    gj4 gj4Var = dj4Var.K;
                    gj4Var.a = true;
                    gj4Var.b = true;
                }
                if (z2) {
                    dj4Var.y = true;
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (z3 || Math.abs(dj4Var.b0 - currentTimeMillis) > 30) {
                    dj4Var.b0 = currentTimeMillis;
                    dj4Var.e0.run();
                    return;
                }
                return;
            default:
                z zVar = (z) this.e;
                boolean z4 = this.b;
                boolean z5 = this.c;
                boolean z6 = this.d;
                if (!zVar.A && (y9dVar = zVar.R) != null && (dadVar = y9dVar.g) != null && dadVar.w && !dadVar.x) {
                    dadVar.l(z4, z5, z6);
                    return;
                }
                return;
        }
    }
}
