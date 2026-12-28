package defpackage;

import android.os.Bundle;
public final class nz1 extends yv1 {
    public boolean je;
    public final qzc ke;
    public final qzc le;
    public final long me;

    public nz1(Bundle bundle, qzc qzcVar, qzc qzcVar2, long j) {
        super(bundle);
        this.ke = qzcVar;
        this.le = qzcVar2;
        this.me = j;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.je) {
            this.je = true;
            u41.b0(this).I(2131623990, ki6.a0(null, null, 2131751662, n6f.r(this.ke)), nm.S2(ki6.a0(null, null, 2131751663, n6f.r(this.le)), -1, 0, new tu(this, this.me, (byte) 6), null)).j();
        }
    }
}
