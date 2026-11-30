package defpackage;

import org.telegram.utils.twidget.z;
public final class ng4 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Object e;

    public ng4(Object obj, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    @Override
    public final void run() {
        n3d n3dVar;
        s3d s3dVar;
        switch (this.a) {
            case 0:
                og4 og4Var = (og4) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                boolean z3 = this.d;
                if (z) {
                    rg4 rg4Var = og4Var.K;
                    rg4Var.a = true;
                    rg4Var.b = true;
                }
                if (z2) {
                    og4Var.y = true;
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (z3 || Math.abs(og4Var.b0 - currentTimeMillis) > 30) {
                    og4Var.b0 = currentTimeMillis;
                    og4Var.e0.run();
                    return;
                }
                return;
            default:
                z zVar = (z) this.e;
                boolean z4 = this.b;
                boolean z5 = this.c;
                boolean z6 = this.d;
                if (!zVar.A && (n3dVar = zVar.R) != null && (s3dVar = n3dVar.g) != null && s3dVar.w && !s3dVar.x) {
                    s3dVar.l(z4, z5, z6);
                    return;
                }
                return;
        }
    }
}
