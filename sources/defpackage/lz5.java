package defpackage;

import android.app.Activity;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class lz5 extends ov1 {
    public boolean Nd;
    public final boolean Od;
    public final long Pd;
    public final mz5 Qd;

    public lz5(mz5 mz5Var, Bundle bundle, boolean z, long j) {
        super(bundle);
        this.Qd = mz5Var;
        this.Od = z;
        this.Pd = j;
        this.Nd = false;
    }

    public final void Fd(long j, TLRPC.Chat chat) {
        boolean z;
        if (!gl.D1(getParentActivity())) {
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
        vob.c(parentActivity, i, j2, f, null, z, chat.creator, this.Qd.H0);
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.Nd && this.Od) {
            this.Nd = true;
            fg7 messagesController = getMessagesController();
            long j = this.Pd;
            TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
            if (ae2.h(M0)) {
                h31 K = p31.b0(this).K(2131623990, ve6.M0(2131748817, null), ve6.M0(2131748816, null), new xf2(this, j, M0, (byte) 25));
                K.s = false;
                K.k(true);
                return;
            }
            h31 Q = p31.b0(this).Q(2131623990, 36, ve6.M0(2131748817, null));
            Q.s = false;
            Q.k(true);
        }
    }
}
