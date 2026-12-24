package defpackage;

import android.app.Activity;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class k96 extends yx1 {
    public boolean ie;
    public final boolean je;
    public final long ke;
    public final l96 le;

    public k96(l96 l96Var, Bundle bundle, boolean z, long j) {
        super(bundle);
        this.le = l96Var;
        this.je = z;
        this.ke = j;
        this.ie = false;
    }

    public final void Vd(long j, TLRPC.Chat chat) {
        boolean z;
        if (!cn.G1(getParentActivity())) {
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
        b4c.c(parentActivity, i, j2, f, null, z, chat.creator, this.le.K0);
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.ie && this.je) {
            this.ie = true;
            pq7 messagesController = getMessagesController();
            long j = this.ke;
            TLRPC.Chat N0 = messagesController.N0(Long.valueOf(j));
            if (hh2.h(N0)) {
                w51 K = d61.b0(this).K(2131623990, xo6.M0(2131748710, null), xo6.M0(2131748709, null), new ij2(this, j, N0, (byte) 27));
                K.s = false;
                K.k(true);
                return;
            }
            w51 Q = d61.b0(this).Q(2131623990, 36, xo6.M0(2131748710, null));
            Q.s = false;
            Q.k(true);
        }
    }
}
