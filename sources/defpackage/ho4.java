package defpackage;

import org.telegram.utils.twidget.z;
public final class ho4 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Object e;

    public ho4(Object obj, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    @Override
    public final void run() {
        mnd mndVar;
        rnd rndVar;
        switch (this.a) {
            case 0:
                io4 io4Var = (io4) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                boolean z3 = this.d;
                if (z) {
                    no4 no4Var = io4Var.N;
                    no4Var.a = true;
                    no4Var.b = true;
                }
                if (z2) {
                    io4Var.y = true;
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (z3 || Math.abs(io4Var.e0 - currentTimeMillis) > 30) {
                    io4Var.e0 = currentTimeMillis;
                    io4Var.h0.run();
                    return;
                }
                return;
            default:
                z zVar = (z) this.e;
                boolean z4 = this.b;
                boolean z5 = this.c;
                boolean z6 = this.d;
                if (!zVar.A && (mndVar = zVar.R) != null && (rndVar = mndVar.g) != null && rndVar.w && !rndVar.x) {
                    rndVar.l(z4, z5, z6);
                    return;
                }
                return;
        }
    }
}
