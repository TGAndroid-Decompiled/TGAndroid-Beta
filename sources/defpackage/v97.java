package defpackage;

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.tl.TL_update;
public final class v97 implements Runnable {
    public final byte a;
    public final ye7 b;
    public final TL_update.TL_updatePeerBlocked c;

    public v97(ye7 ye7Var, TL_update.TL_updatePeerBlocked tL_updatePeerBlocked, byte b) {
        this.a = b;
        this.b = ye7Var;
        this.c = tL_updatePeerBlocked;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_update.TL_updatePeerBlocked tL_updatePeerBlocked = this.c;
        ye7 ye7Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new v97(ye7Var, tL_updatePeerBlocked, (byte) 1));
                return;
            default:
                long B1 = s67.B1(tL_updatePeerBlocked.peer_id);
                boolean z = tL_updatePeerBlocked.blocked;
                LongSparseIntArray longSparseIntArray = ye7Var.x0;
                if (z) {
                    if (longSparseIntArray.indexOfKey(B1) < 0) {
                        longSparseIntArray.put(B1, 1);
                    }
                } else {
                    longSparseIntArray.delete(B1);
                }
                ye7Var.getNotificationCenter().k(44, new Object[0]);
                ye7Var.P1().m0(B1, tL_updatePeerBlocked.blocked_my_stories_from, false);
                return;
        }
    }
}
