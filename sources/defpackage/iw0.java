package defpackage;

import android.os.Bundle;
public final class iw0 extends yv1 {
    public final byte je = 1;
    public boolean ke;
    public final k2d le;
    public final long me;
    public final Object ne;

    public iw0(Bundle bundle, k2d k2dVar, k2d[] k2dVarArr, long j) {
        super(bundle);
        this.le = k2dVar;
        this.ne = k2dVarArr;
        this.me = j;
    }

    @Override
    public final void onBecomeFullyVisible() {
        byte b = this.je;
        long j = this.me;
        Object obj = this.ne;
        k2d k2dVar = this.le;
        switch (b) {
            case 0:
                super.onBecomeFullyVisible();
                if (!this.ke) {
                    this.ke = true;
                    v41.b0(this).I(2131623990, fj6.a0(null, null, 2131751662, faf.r(k2dVar)), nm.S2(fj6.a0(null, null, 2131751663, faf.r(((hx0) obj).b0)), -1, 0, new tu(this, j, (byte) 3), null)).j();
                    return;
                }
                return;
            default:
                super.onBecomeFullyVisible();
                if (!this.ke) {
                    this.ke = true;
                    v41.b0(this).I(2131623990, fj6.a0(null, null, 2131751662, faf.r(k2dVar)), nm.S2(fj6.a0(null, null, 2131751663, faf.r(((k2d[]) obj)[0])), -1, 0, new tu(this, j, (byte) 18), null)).j();
                    return;
                }
                return;
        }
    }

    public iw0(hx0 hx0Var, Bundle bundle, k2d k2dVar, long j) {
        super(bundle);
        this.ne = hx0Var;
        this.le = k2dVar;
        this.me = j;
    }
}
