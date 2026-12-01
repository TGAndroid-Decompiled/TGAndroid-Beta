package defpackage;

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.tl.TL_update;
public final class cb7 implements Runnable {
    public final byte a;
    public final fg7 b;
    public final TL_update.TL_updatePeerBlocked c;

    public cb7(fg7 fg7Var, TL_update.TL_updatePeerBlocked tL_updatePeerBlocked, byte b) {
        this.a = b;
        this.b = fg7Var;
        this.c = tL_updatePeerBlocked;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_update.TL_updatePeerBlocked tL_updatePeerBlocked = this.c;
        fg7 fg7Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new cb7(fg7Var, tL_updatePeerBlocked, (byte) 1));
                return;
            default:
                long B1 = z77.B1(tL_updatePeerBlocked.peer_id);
                boolean z = tL_updatePeerBlocked.blocked;
                LongSparseIntArray longSparseIntArray = fg7Var.x0;
                if (z) {
                    if (longSparseIntArray.indexOfKey(B1) < 0) {
                        longSparseIntArray.put(B1, 1);
                    }
                } else {
                    longSparseIntArray.delete(B1);
                }
                fg7Var.getNotificationCenter().k(44, new Object[0]);
                fg7Var.O1().m0(B1, tL_updatePeerBlocked.blocked_my_stories_from, false);
                return;
        }
    }
}
