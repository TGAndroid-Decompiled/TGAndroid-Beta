package defpackage;

import android.os.Bundle;
public final class oz1 extends yv1 {
    public boolean je;
    public final k2d ke;
    public final k2d le;
    public final long me;

    public oz1(Bundle bundle, k2d k2dVar, k2d k2dVar2, long j) {
        super(bundle);
        this.ke = k2dVar;
        this.le = k2dVar2;
        this.me = j;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.je) {
            this.je = true;
            v41.b0(this).I(2131623990, fj6.a0(null, null, 2131751662, faf.r(this.ke)), nm.S2(fj6.a0(null, null, 2131751663, faf.r(this.le)), -1, 0, new tu(this, this.me, (byte) 6), null)).j();
        }
    }
}
