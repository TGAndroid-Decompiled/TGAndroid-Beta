package defpackage;

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.tl.TL_update;
public final class ee7 implements Runnable {
    public final byte a;
    public final ij7 b;
    public final TL_update.TL_updatePeerBlocked c;

    public ee7(ij7 ij7Var, TL_update.TL_updatePeerBlocked tL_updatePeerBlocked, byte b) {
        this.a = b;
        this.b = ij7Var;
        this.c = tL_updatePeerBlocked;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_update.TL_updatePeerBlocked tL_updatePeerBlocked = this.c;
        ij7 ij7Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new ee7(ij7Var, tL_updatePeerBlocked, (byte) 1));
                return;
            default:
                long C1 = xa7.C1(tL_updatePeerBlocked.peer_id);
                boolean z = tL_updatePeerBlocked.blocked;
                LongSparseIntArray longSparseIntArray = ij7Var.z0;
                if (z) {
                    if (longSparseIntArray.indexOfKey(C1) < 0) {
                        longSparseIntArray.put(C1, 1);
                    }
                } else {
                    longSparseIntArray.delete(C1);
                }
                ij7Var.getNotificationCenter().k(46, new Object[0]);
                ij7Var.O1().m0(C1, tL_updatePeerBlocked.blocked_my_stories_from, false);
                return;
        }
    }
}
