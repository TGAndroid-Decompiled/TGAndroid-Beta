package defpackage;

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.tl.TL_update;
public final class gc7 implements Runnable {
    public final byte a;
    public final kh7 b;
    public final TL_update.TL_updatePeerBlocked c;

    public gc7(kh7 kh7Var, TL_update.TL_updatePeerBlocked tL_updatePeerBlocked, byte b) {
        this.a = b;
        this.b = kh7Var;
        this.c = tL_updatePeerBlocked;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_update.TL_updatePeerBlocked tL_updatePeerBlocked = this.c;
        kh7 kh7Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new gc7(kh7Var, tL_updatePeerBlocked, (byte) 1));
                return;
            default:
                long C1 = e97.C1(tL_updatePeerBlocked.peer_id);
                boolean z = tL_updatePeerBlocked.blocked;
                LongSparseIntArray longSparseIntArray = kh7Var.z0;
                if (z) {
                    if (longSparseIntArray.indexOfKey(C1) < 0) {
                        longSparseIntArray.put(C1, 1);
                    }
                } else {
                    longSparseIntArray.delete(C1);
                }
                kh7Var.getNotificationCenter().k(46, new Object[0]);
                kh7Var.O1().m0(C1, tL_updatePeerBlocked.blocked_my_stories_from, false);
                return;
        }
    }
}
