package defpackage;

import android.app.Activity;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class c96 extends rx1 {
    public boolean je;
    public final boolean ke;
    public final long le;
    public final d96 me;

    public c96(d96 d96Var, Bundle bundle, boolean z, long j) {
        super(bundle);
        this.me = d96Var;
        this.ke = z;
        this.le = j;
        this.je = false;
    }

    public final void ae(long j, TLRPC.Chat chat) {
        boolean z;
        if (!an.G1(getParentActivity())) {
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
        gnd.c(parentActivity, i, j2, f, null, z, chat.creator, this.me.K0);
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.je && this.ke) {
            this.je = true;
            kq7 messagesController = getMessagesController();
            long j = this.le;
            TLRPC.Chat O0 = messagesController.O0(Long.valueOf(j));
            if (yg2.h(O0)) {
                q51 K = x51.b0(this).K(2131623990, qo6.M0(2131748713, null), qo6.M0(2131748712, null), new zi2(this, j, O0, (byte) 27));
                K.s = false;
                K.k(true);
                return;
            }
            q51 Q = x51.b0(this).Q(2131623990, 36, qo6.M0(2131748713, null));
            Q.s = false;
            Q.k(true);
        }
    }
}
