package defpackage;

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.tl.TL_update;
public final class td7 implements Runnable {
    public final byte a;
    public final xi7 b;
    public final TL_update.TL_updatePeerBlocked c;

    public td7(xi7 xi7Var, TL_update.TL_updatePeerBlocked tL_updatePeerBlocked, byte b) {
        this.a = b;
        this.b = xi7Var;
        this.c = tL_updatePeerBlocked;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_update.TL_updatePeerBlocked tL_updatePeerBlocked = this.c;
        xi7 xi7Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new td7(xi7Var, tL_updatePeerBlocked, (byte) 1));
                return;
            default:
                long C1 = pa7.C1(tL_updatePeerBlocked.peer_id);
                boolean z = tL_updatePeerBlocked.blocked;
                LongSparseIntArray longSparseIntArray = xi7Var.z0;
                if (z) {
                    if (longSparseIntArray.indexOfKey(C1) < 0) {
                        longSparseIntArray.put(C1, 1);
                    }
                } else {
                    longSparseIntArray.delete(C1);
                }
                xi7Var.getNotificationCenter().k(46, new Object[0]);
                xi7Var.O1().m0(C1, tL_updatePeerBlocked.blocked_my_stories_from, false);
                return;
        }
    }
}
