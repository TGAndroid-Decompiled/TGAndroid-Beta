package defpackage;

import org.telegram.utils.twidget.z;
public final class li4 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Object e;

    public li4(Object obj, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    @Override
    public final void run() {
        j7d j7dVar;
        o7d o7dVar;
        switch (this.a) {
            case 0:
                mi4 mi4Var = (mi4) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                boolean z3 = this.d;
                if (z) {
                    pi4 pi4Var = mi4Var.K;
                    pi4Var.a = true;
                    pi4Var.b = true;
                }
                if (z2) {
                    mi4Var.y = true;
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (z3 || Math.abs(mi4Var.b0 - currentTimeMillis) > 30) {
                    mi4Var.b0 = currentTimeMillis;
                    mi4Var.e0.run();
                    return;
                }
                return;
            default:
                z zVar = (z) this.e;
                boolean z4 = this.b;
                boolean z5 = this.c;
                boolean z6 = this.d;
                if (!zVar.A && (j7dVar = zVar.R) != null && (o7dVar = j7dVar.g) != null && o7dVar.w && !o7dVar.x) {
                    o7dVar.l(z4, z5, z6);
                    return;
                }
                return;
        }
    }
}
