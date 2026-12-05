package defpackage;

import org.telegram.utils.twidget.z;
public final class ui4 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Object e;

    public ui4(Object obj, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    @Override
    public final void run() {
        z8d z8dVar;
        e9d e9dVar;
        switch (this.a) {
            case 0:
                vi4 vi4Var = (vi4) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                boolean z3 = this.d;
                if (z) {
                    zi4 zi4Var = vi4Var.K;
                    zi4Var.a = true;
                    zi4Var.b = true;
                }
                if (z2) {
                    vi4Var.y = true;
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (z3 || Math.abs(vi4Var.b0 - currentTimeMillis) > 30) {
                    vi4Var.b0 = currentTimeMillis;
                    vi4Var.e0.run();
                    return;
                }
                return;
            default:
                z zVar = (z) this.e;
                boolean z4 = this.b;
                boolean z5 = this.c;
                boolean z6 = this.d;
                if (!zVar.A && (z8dVar = zVar.R) != null && (e9dVar = z8dVar.g) != null && e9dVar.w && !e9dVar.x) {
                    e9dVar.l(z4, z5, z6);
                    return;
                }
                return;
        }
    }
}
