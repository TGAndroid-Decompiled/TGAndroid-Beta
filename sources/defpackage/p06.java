package defpackage;

import android.app.Activity;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class p06 extends bw1 {
    public boolean Vd;
    public final boolean Wd;
    public final long Xd;
    public final q06 Yd;

    public p06(q06 q06Var, Bundle bundle, boolean z, long j) {
        super(bundle);
        this.Yd = q06Var;
        this.Wd = z;
        this.Xd = j;
        this.Vd = false;
    }

    public final void Id(long j, TLRPC.Chat chat) {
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
        crb.c(parentActivity, i, j2, f, null, z, chat.creator, this.Yd.H0);
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.Vd && this.Wd) {
            this.Vd = true;
            kh7 messagesController = getMessagesController();
            long j = this.Xd;
            TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
            if (ne2.h(M0)) {
                u31 K = c41.b0(this).K(2131623990, ag6.M0(2131748817, null), ag6.M0(2131748816, null), new kg2(this, j, M0, (byte) 25));
                K.s = false;
                K.k(true);
                return;
            }
            u31 Q = c41.b0(this).Q(2131623990, 36, ag6.M0(2131748817, null));
            Q.s = false;
            Q.k(true);
        }
    }
}
