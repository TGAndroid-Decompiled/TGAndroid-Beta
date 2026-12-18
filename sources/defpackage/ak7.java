package defpackage;

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.tl.TL_update;
public final class ak7 implements Runnable {
    public final byte a;
    public final ep7 b;
    public final TL_update.TL_updatePeerBlocked c;

    public ak7(ep7 ep7Var, TL_update.TL_updatePeerBlocked tL_updatePeerBlocked, byte b) {
        this.a = b;
        this.b = ep7Var;
        this.c = tL_updatePeerBlocked;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_update.TL_updatePeerBlocked tL_updatePeerBlocked = this.c;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new ak7(ep7Var, tL_updatePeerBlocked, (byte) 1));
                return;
            default:
                long C1 = ug7.C1(tL_updatePeerBlocked.peer_id);
                boolean z = tL_updatePeerBlocked.blocked;
                LongSparseIntArray longSparseIntArray = ep7Var.C0;
                if (z) {
                    if (longSparseIntArray.indexOfKey(C1) < 0) {
                        longSparseIntArray.put(C1, 1);
                    }
                } else {
                    longSparseIntArray.delete(C1);
                }
                ep7Var.getNotificationCenter().k(46, new Object[0]);
                ep7Var.O1().m0(C1, tL_updatePeerBlocked.blocked_my_stories_from, false);
                return;
        }
    }
}
