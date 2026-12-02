package defpackage;

import android.app.Activity;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class f06 extends bw1 {
    public boolean Nd;
    public final boolean Od;
    public final long Pd;
    public final g06 Qd;

    public f06(g06 g06Var, Bundle bundle, boolean z, long j) {
        super(bundle);
        this.Qd = g06Var;
        this.Od = z;
        this.Pd = j;
        this.Nd = false;
    }

    public final void Hd(long j, TLRPC.Chat chat) {
        boolean z;
        if (!ol.D1(getParentActivity())) {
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
        ppb.c(parentActivity, i, j2, f, null, z, chat.creator, this.Qd.H0);
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.Nd && this.Od) {
            this.Nd = true;
            zg7 messagesController = getMessagesController();
            long j = this.Pd;
            TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
            if (ne2.h(M0)) {
                t31 K = b41.b0(this).K(2131623990, pf6.M0(2131748817, null), pf6.M0(2131748816, null), new kg2(this, j, M0, (byte) 25));
                K.s = false;
                K.k(true);
                return;
            }
            t31 Q = b41.b0(this).Q(2131623990, 36, pf6.M0(2131748817, null));
            Q.s = false;
            Q.k(true);
        }
    }
}
