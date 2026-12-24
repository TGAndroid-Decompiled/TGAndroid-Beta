package defpackage;

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.tl.TL_update;
public final class lf7 implements Runnable {
    public final byte a;
    public final pk7 b;
    public final TL_update.TL_updatePeerBlocked c;

    public lf7(pk7 pk7Var, TL_update.TL_updatePeerBlocked tL_updatePeerBlocked, byte b) {
        this.a = b;
        this.b = pk7Var;
        this.c = tL_updatePeerBlocked;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_update.TL_updatePeerBlocked tL_updatePeerBlocked = this.c;
        pk7 pk7Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new lf7(pk7Var, tL_updatePeerBlocked, (byte) 1));
                return;
            default:
                long F1 = fc7.F1(tL_updatePeerBlocked.peer_id);
                boolean z = tL_updatePeerBlocked.blocked;
                LongSparseIntArray longSparseIntArray = pk7Var.z0;
                if (z) {
                    if (longSparseIntArray.indexOfKey(F1) < 0) {
                        longSparseIntArray.put(F1, 1);
                    }
                } else {
                    longSparseIntArray.delete(F1);
                }
                pk7Var.getNotificationCenter().k(46, new Object[0]);
                pk7Var.Q1().m0(F1, tL_updatePeerBlocked.blocked_my_stories_from, false);
                return;
        }
    }
}
