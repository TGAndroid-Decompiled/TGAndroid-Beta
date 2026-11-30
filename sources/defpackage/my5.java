package defpackage;

import android.app.Activity;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class my5 extends cv1 {
    public boolean Nd;
    public final boolean Od;
    public final long Pd;
    public final ny5 Qd;

    public my5(ny5 ny5Var, Bundle bundle, boolean z, long j) {
        super(bundle);
        this.Qd = ny5Var;
        this.Od = z;
        this.Pd = j;
        this.Nd = false;
    }

    public final void Gd(long j, TLRPC.Chat chat) {
        boolean z;
        if (!hl.D1(getParentActivity())) {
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
        pnb.c(parentActivity, i, j2, f, null, z, chat.creator, this.Qd.J0);
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.Nd && this.Od) {
            this.Nd = true;
            ef7 messagesController = getMessagesController();
            long j = this.Pd;
            TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
            if (gd2.h(M0)) {
                w21 K = e31.b0(this).K(2131623990, xd6.M0(2131748817, null), xd6.M0(2131748816, null), new ef2(this, j, M0, (byte) 25));
                K.s = false;
                K.k(true);
                return;
            }
            w21 Q = e31.b0(this).Q(2131623990, 36, xd6.M0(2131748817, null));
            Q.s = false;
            Q.k(true);
        }
    }
}
