package defpackage;

import android.app.Activity;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class u06 extends gw1 {
    public boolean Vd;
    public final boolean Wd;
    public final long Xd;
    public final v06 Yd;

    public u06(v06 v06Var, Bundle bundle, boolean z, long j) {
        super(bundle);
        this.Yd = v06Var;
        this.Wd = z;
        this.Xd = j;
        this.Vd = false;
    }

    public final void Jd(long j, TLRPC.Chat chat) {
        boolean z;
        if (!ul.E1(getParentActivity())) {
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
        jrb.c(parentActivity, i, j2, f, null, z, chat.creator, this.Yd.H0);
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.Vd && this.Wd) {
            this.Vd = true;
            qh7 messagesController = getMessagesController();
            long j = this.Xd;
            TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
            if (se2.h(M0)) {
                z31 K = h41.b0(this).K(2131623990, fg6.M0(2131748818, null), fg6.M0(2131748817, null), new pg2(this, j, M0, (byte) 25));
                K.s = false;
                K.k(true);
                return;
            }
            z31 Q = h41.b0(this).Q(2131623990, 36, fg6.M0(2131748818, null));
            Q.s = false;
            Q.k(true);
        }
    }
}
