package defpackage;

import android.app.Activity;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class jx5 extends cv1 {
    public boolean Kd;
    public final boolean Ld;
    public final long Md;
    public final kx5 Nd;

    public jx5(kx5 kx5Var, Bundle bundle, boolean z, long j) {
        super(bundle);
        this.Nd = kx5Var;
        this.Ld = z;
        this.Md = j;
        this.Kd = false;
    }

    public final void Gd(long j, TLRPC.Chat chat) {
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
        hmb.c(parentActivity, i, j2, f, null, z, chat.creator, this.Nd.J0);
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.Kd && this.Ld) {
            this.Kd = true;
            ce7 messagesController = getMessagesController();
            long j = this.Md;
            TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
            if (fd2.h(M0)) {
                w21 K = e31.b0(this).K(2131623990, sc6.M0(2131748817, null), sc6.M0(2131748816, null), new df2(this, j, M0, (byte) 25));
                K.s = false;
                K.k(true);
                return;
            }
            w21 Q = e31.b0(this).Q(2131623990, 36, sc6.M0(2131748817, null));
            Q.s = false;
            Q.k(true);
        }
    }
}
