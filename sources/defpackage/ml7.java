package defpackage;

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.tl.TL_update;
public final class ml7 implements Runnable {
    public final byte a;
    public final pq7 b;
    public final TL_update.TL_updatePeerBlocked c;

    public ml7(pq7 pq7Var, TL_update.TL_updatePeerBlocked tL_updatePeerBlocked, byte b) {
        this.a = b;
        this.b = pq7Var;
        this.c = tL_updatePeerBlocked;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_update.TL_updatePeerBlocked tL_updatePeerBlocked = this.c;
        pq7 pq7Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new ml7(pq7Var, tL_updatePeerBlocked, (byte) 1));
                return;
            default:
                long F1 = fi7.F1(tL_updatePeerBlocked.peer_id);
                boolean z = tL_updatePeerBlocked.blocked;
                LongSparseIntArray longSparseIntArray = pq7Var.C0;
                if (z) {
                    if (longSparseIntArray.indexOfKey(F1) < 0) {
                        longSparseIntArray.put(F1, 1);
                    }
                } else {
                    longSparseIntArray.delete(F1);
                }
                pq7Var.getNotificationCenter().k(46, new Object[0]);
                pq7Var.R1().m0(F1, tL_updatePeerBlocked.blocked_my_stories_from, false);
                return;
        }
    }
}
