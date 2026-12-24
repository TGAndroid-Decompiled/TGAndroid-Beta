package defpackage;

import android.app.Activity;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class i36 extends zv1 {
    public boolean be;
    public final boolean ce;
    public final long de;
    public final j36 ee;

    public i36(j36 j36Var, Bundle bundle, boolean z, long j) {
        super(bundle);
        this.ee = j36Var;
        this.ce = z;
        this.de = j;
        this.be = false;
    }

    public final void Md(long j, TLRPC.Chat chat) {
        boolean z;
        if (!bm.G1(getParentActivity())) {
            return;
        }
        Activity parentActivity = getParentActivity();
        int i = this.currentAccount;
        long j2 = -j;
        TLRPC.User f = getUserConfig().f();
        if (chat.admin_rights != null) {
            z = true;
        } else {
            z = false;
        }
        gwb.c(parentActivity, i, j2, f, null, z, chat.creator, this.ee.H0);
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.be && this.ce) {
            this.be = true;
            pk7 messagesController = getMessagesController();
            long j = this.de;
            TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
            if (bf2.h(M0)) {
                b41 K = j41.b0(this).K(2131623990, wi6.M0(2131748743, null), wi6.M0(2131748742, null), new bh2(this, j, M0, (byte) 25));
                K.s = false;
                K.k(true);
                return;
            }
            b41 Q = j41.b0(this).Q(2131623990, 36, wi6.M0(2131748743, null));
            Q.s = false;
            Q.k(true);
        }
    }
}
