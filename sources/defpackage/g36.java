package defpackage;

import android.app.Activity;
import android.os.Bundle;
public final class g36 extends yv1 {
    public boolean je;
    public final boolean ke;
    public final long le;
    public final h36 me;

    public g36(h36 h36Var, Bundle bundle, boolean z, long j) {
        super(bundle);
        this.me = h36Var;
        this.ke = z;
        this.le = j;
        this.je = false;
    }

    public final void ce(long j, bxb bxbVar) {
        boolean z;
        if (!nm.G1(getParentActivity())) {
            return;
        }
        Activity parentActivity = getParentActivity();
        int i = this.currentAccount;
        long j2 = -j;
        k2d f = getUserConfig().f();
        if (bxbVar.admin_rights != null) {
            z = true;
        } else {
            z = false;
        }
        phe.c(parentActivity, i, j2, f, null, z, bxbVar.creator, this.me.K0);
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.je && this.ke) {
            this.je = true;
            mk7 messagesController = getMessagesController();
            long j = this.le;
            bxb O0 = messagesController.O0(Long.valueOf(j));
            if (qe2.h(O0)) {
                o41 K = v41.b0(this).K(2131623990, fj6.M0(2131748713, null), fj6.M0(2131748712, null), new og2(this, j, O0, (byte) 27));
                K.s = false;
                K.k(true);
                return;
            }
            o41 Q = v41.b0(this).Q(2131623990, 36, fj6.M0(2131748713, null));
            Q.s = false;
            Q.k(true);
        }
    }
}
