package defpackage;

import android.os.Bundle;
public final class ug9 extends wu1 {
    public boolean je;
    public final nxc ke;
    public final long le;

    public ug9(Bundle bundle, nxc nxcVar, long j) {
        super(bundle);
        this.ke = nxcVar;
        this.le = j;
        this.je = false;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.je) {
            this.je = true;
            c41 O = j41.b0(this).O(roe.b(this.ke), rf6.M0(2131752828, null), rf6.a0(null, null, 2131752829, nth.r(this.currentAccount, this.le)));
            O.s = false;
            O.j();
            zl4 zl4Var = this.S9;
            if (zl4Var != null) {
                zl4Var.c(true);
            }
        }
    }
}
