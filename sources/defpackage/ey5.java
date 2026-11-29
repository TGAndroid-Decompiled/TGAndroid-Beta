package defpackage;

import android.app.Activity;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class ey5 extends zv1 {
    public boolean Md;
    public final boolean Nd;
    public final long Od;
    public final fy5 Pd;

    public ey5(fy5 fy5Var, Bundle bundle, boolean z, long j) {
        super(bundle);
        this.Pd = fy5Var;
        this.Nd = z;
        this.Od = j;
        this.Md = false;
    }

    public final void Id(long j, TLRPC.Chat chat) {
        boolean z;
        if (!hm.C1(getParentActivity())) {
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
        tmb.c(parentActivity, i, j2, f, null, z, chat.creator, this.Pd.J0);
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.Md && this.Nd) {
            this.Md = true;
            ye7 messagesController = getMessagesController();
            long j = this.Od;
            TLRPC.Chat N0 = messagesController.N0(Long.valueOf(j));
            if (de2.h(N0)) {
                v31 K = d41.b0(this).K(2131623990, nd6.M0(2131748793, null), nd6.M0(2131748792, null), new ag2(this, j, N0, (byte) 25));
                K.s = false;
                K.k(true);
                return;
            }
            v31 Q = d41.b0(this).Q(2131623990, 36, nd6.M0(2131748793, null));
            Q.s = false;
            Q.k(true);
        }
    }
}
