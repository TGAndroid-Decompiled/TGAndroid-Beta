package defpackage;

import android.app.Activity;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class c86 extends zw1 {
    public boolean ce;
    public final boolean de;
    public final long ee;
    public final d86 fe;

    public c86(d86 d86Var, Bundle bundle, boolean z, long j) {
        super(bundle);
        this.fe = d86Var;
        this.de = z;
        this.ee = j;
        this.ce = false;
    }

    public final void Pd(long j, TLRPC.Chat chat) {
        boolean z;
        if (!cm.F1(getParentActivity())) {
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
        a2c.c(parentActivity, i, j2, f, null, z, chat.creator, this.fe.K0);
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.ce && this.de) {
            this.ce = true;
            ep7 messagesController = getMessagesController();
            long j = this.ee;
            TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
            if (dg2.h(M0)) {
                w41 K = d51.b0(this).K(2131623990, on6.M0(2131748756, null), on6.M0(2131748755, null), new ei2(this, j, M0, (byte) 27));
                K.s = false;
                K.k(true);
                return;
            }
            w41 Q = d51.b0(this).Q(2131623990, 36, on6.M0(2131748756, null));
            Q.s = false;
            Q.k(true);
        }
    }
}
