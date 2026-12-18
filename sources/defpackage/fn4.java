package defpackage;

import org.telegram.utils.twidget.z;
public final class fn4 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Object e;

    public fn4(Object obj, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    @Override
    public final void run() {
        hmd hmdVar;
        mmd mmdVar;
        switch (this.a) {
            case 0:
                gn4 gn4Var = (gn4) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                boolean z3 = this.d;
                if (z) {
                    ln4 ln4Var = gn4Var.N;
                    ln4Var.a = true;
                    ln4Var.b = true;
                }
                if (z2) {
                    gn4Var.y = true;
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (z3 || Math.abs(gn4Var.e0 - currentTimeMillis) > 30) {
                    gn4Var.e0 = currentTimeMillis;
                    gn4Var.h0.run();
                    return;
                }
                return;
            default:
                z zVar = (z) this.e;
                boolean z4 = this.b;
                boolean z5 = this.c;
                boolean z6 = this.d;
                if (!zVar.A && (hmdVar = zVar.R) != null && (mmdVar = hmdVar.g) != null && mmdVar.w && !mmdVar.x) {
                    mmdVar.l(z4, z5, z6);
                    return;
                }
                return;
        }
    }
}
