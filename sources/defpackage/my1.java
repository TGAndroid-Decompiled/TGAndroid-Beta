package defpackage;

import android.os.Bundle;
public final class my1 extends wu1 {
    public boolean je;
    public final s8d ke;
    public final s8d le;
    public final long me;

    public my1(Bundle bundle, s8d s8dVar, s8d s8dVar2, long j) {
        super(bundle);
        this.ke = s8dVar;
        this.le = s8dVar2;
        this.me = j;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.je) {
            this.je = true;
            j41.b0(this).I(2131623990, rf6.a0(null, null, 2131751662, iif.r(this.ke)), pm.S2(rf6.a0(null, null, 2131751663, iif.r(this.le)), -1, 0, new uu(this, this.me, (byte) 6), null)).j();
        }
    }
}
