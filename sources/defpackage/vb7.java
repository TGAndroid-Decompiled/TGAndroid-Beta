package defpackage;

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.tl.TL_update;
public final class vb7 implements Runnable {
    public final byte a;
    public final ah7 b;
    public final TL_update.TL_updatePeerBlocked c;

    public vb7(ah7 ah7Var, TL_update.TL_updatePeerBlocked tL_updatePeerBlocked, byte b) {
        this.a = b;
        this.b = ah7Var;
        this.c = tL_updatePeerBlocked;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_update.TL_updatePeerBlocked tL_updatePeerBlocked = this.c;
        ah7 ah7Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new vb7(ah7Var, tL_updatePeerBlocked, (byte) 1));
                return;
            default:
                long C1 = u87.C1(tL_updatePeerBlocked.peer_id);
                boolean z = tL_updatePeerBlocked.blocked;
                LongSparseIntArray longSparseIntArray = ah7Var.z0;
                if (z) {
                    if (longSparseIntArray.indexOfKey(C1) < 0) {
                        longSparseIntArray.put(C1, 1);
                    }
                } else {
                    longSparseIntArray.delete(C1);
                }
                ah7Var.getNotificationCenter().k(44, new Object[0]);
                ah7Var.O1().m0(C1, tL_updatePeerBlocked.blocked_my_stories_from, false);
                return;
        }
    }
}
