package defpackage;

import android.app.Activity;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class h96 extends wx1 {
    public boolean ie;
    public final boolean je;
    public final long ke;
    public final i96 le;

    public h96(i96 i96Var, Bundle bundle, boolean z, long j) {
        super(bundle);
        this.le = i96Var;
        this.je = z;
        this.ke = j;
        this.ie = false;
    }

    public final void Wd(long j, TLRPC.Chat chat) {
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
        v2c.c(parentActivity, i, j2, f, null, z, chat.creator, this.le.K0);
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.ie && this.je) {
            this.ie = true;
            cq7 messagesController = getMessagesController();
            long j = this.ke;
            TLRPC.Chat O0 = messagesController.O0(Long.valueOf(j));
            if (fh2.h(O0)) {
                u51 K = b61.b0(this).K(2131623990, uo6.M0(2131748713, null), uo6.M0(2131748712, null), new gj2(this, j, O0, (byte) 27));
                K.s = false;
                K.k(true);
                return;
            }
            u51 Q = b61.b0(this).Q(2131623990, 36, uo6.M0(2131748713, null));
            Q.s = false;
            Q.k(true);
        }
    }
}
