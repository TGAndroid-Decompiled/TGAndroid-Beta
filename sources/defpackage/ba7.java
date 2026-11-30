package defpackage;

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.tl.TL_update;
public final class ba7 implements Runnable {
    public final byte a;
    public final ef7 b;
    public final TL_update.TL_updatePeerBlocked c;

    public ba7(ef7 ef7Var, TL_update.TL_updatePeerBlocked tL_updatePeerBlocked, byte b) {
        this.a = b;
        this.b = ef7Var;
        this.c = tL_updatePeerBlocked;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_update.TL_updatePeerBlocked tL_updatePeerBlocked = this.c;
        ef7 ef7Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new ba7(ef7Var, tL_updatePeerBlocked, (byte) 1));
                return;
            default:
                long B1 = a77.B1(tL_updatePeerBlocked.peer_id);
                boolean z = tL_updatePeerBlocked.blocked;
                LongSparseIntArray longSparseIntArray = ef7Var.x0;
                if (z) {
                    if (longSparseIntArray.indexOfKey(B1) < 0) {
                        longSparseIntArray.put(B1, 1);
                    }
                } else {
                    longSparseIntArray.delete(B1);
                }
                ef7Var.getNotificationCenter().k(44, new Object[0]);
                ef7Var.O1().m0(B1, tL_updatePeerBlocked.blocked_my_stories_from, false);
                return;
        }
    }
}
