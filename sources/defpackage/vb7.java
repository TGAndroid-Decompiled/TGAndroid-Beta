package defpackage;

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.tl.TL_update;
public final class vb7 implements Runnable {
    public final byte a;
    public final zg7 b;
    public final TL_update.TL_updatePeerBlocked c;

    public vb7(zg7 zg7Var, TL_update.TL_updatePeerBlocked tL_updatePeerBlocked, byte b) {
        this.a = b;
        this.b = zg7Var;
        this.c = tL_updatePeerBlocked;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_update.TL_updatePeerBlocked tL_updatePeerBlocked = this.c;
        zg7 zg7Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new vb7(zg7Var, tL_updatePeerBlocked, (byte) 1));
                return;
            default:
                long B1 = t87.B1(tL_updatePeerBlocked.peer_id);
                boolean z = tL_updatePeerBlocked.blocked;
                LongSparseIntArray longSparseIntArray = zg7Var.x0;
                if (z) {
                    if (longSparseIntArray.indexOfKey(B1) < 0) {
                        longSparseIntArray.put(B1, 1);
                    }
                } else {
                    longSparseIntArray.delete(B1);
                }
                zg7Var.getNotificationCenter().k(44, new Object[0]);
                zg7Var.O1().m0(B1, tL_updatePeerBlocked.blocked_my_stories_from, false);
                return;
        }
    }
}
