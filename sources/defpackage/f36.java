package defpackage;

import android.app.Activity;
import android.os.Bundle;
public final class f36 extends yv1 {
    public boolean je;
    public final boolean ke;
    public final long le;
    public final g36 me;

    public f36(g36 g36Var, Bundle bundle, boolean z, long j) {
        super(bundle);
        this.me = g36Var;
        this.ke = z;
        this.le = j;
        this.je = false;
    }

    public final void ae(long j, tub tubVar) {
        boolean z;
        if (!nm.G1(getParentActivity())) {
            return;
        }
        Activity parentActivity = getParentActivity();
        int i = this.currentAccount;
        long j2 = -j;
        qzc f = getUserConfig().f();
        if (tubVar.admin_rights != null) {
            z = true;
        } else {
            z = false;
        }
        tee.c(parentActivity, i, j2, f, null, z, tubVar.creator, this.me.K0);
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.je && this.ke) {
            this.je = true;
            gj7 messagesController = getMessagesController();
            long j = this.le;
            tub O0 = messagesController.O0(Long.valueOf(j));
            if (pe2.h(O0)) {
                n41 K = u41.b0(this).K(2131623990, ki6.M0(2131748713, null), ki6.M0(2131748712, null), new ng2(this, j, O0, (byte) 27));
                K.s = false;
                K.k(true);
                return;
            }
            n41 Q = u41.b0(this).Q(2131623990, 36, ki6.M0(2131748713, null));
            Q.s = false;
            Q.k(true);
        }
    }
}
