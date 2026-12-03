package defpackage;

import android.app.Activity;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class g06 extends cw1 {
    public boolean Qd;
    public final boolean Rd;
    public final long Sd;
    public final h06 Td;

    public g06(h06 h06Var, Bundle bundle, boolean z, long j) {
        super(bundle);
        this.Td = h06Var;
        this.Rd = z;
        this.Sd = j;
        this.Qd = false;
    }

    public final void Hd(long j, TLRPC.Chat chat) {
        boolean z;
        if (!pl.E1(getParentActivity())) {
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
        ppb.c(parentActivity, i, j2, f, null, z, chat.creator, this.Td.H0);
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.Qd && this.Rd) {
            this.Qd = true;
            ah7 messagesController = getMessagesController();
            long j = this.Sd;
            TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
            if (oe2.h(M0)) {
                u31 K = c41.b0(this).K(2131623990, qf6.M0(2131748817, null), qf6.M0(2131748816, null), new lg2(this, j, M0, (byte) 25));
                K.s = false;
                K.k(true);
                return;
            }
            u31 Q = c41.b0(this).Q(2131623990, 36, qf6.M0(2131748817, null));
            Q.s = false;
            Q.k(true);
        }
    }
}
