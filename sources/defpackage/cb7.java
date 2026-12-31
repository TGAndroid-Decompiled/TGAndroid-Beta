package defpackage;

import org.telegram.messenger.support.LongSparseIntArray;
public final class cb7 implements Runnable {
    public final byte a;
    public final gg7 b;
    public final o5d c;

    public cb7(gg7 gg7Var, o5d o5dVar, byte b) {
        this.a = b;
        this.b = gg7Var;
        this.c = o5dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o5d o5dVar = this.c;
        gg7 gg7Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new cb7(gg7Var, o5dVar, (byte) 1));
                return;
            default:
                long G1 = z77.G1(o5dVar.peer_id);
                boolean z = o5dVar.blocked;
                LongSparseIntArray longSparseIntArray = gg7Var.C0;
                if (z) {
                    if (longSparseIntArray.indexOfKey(G1) < 0) {
                        longSparseIntArray.put(G1, 1);
                    }
                } else {
                    longSparseIntArray.delete(G1);
                }
                gg7Var.getNotificationCenter().k(46, new Object[0]);
                gg7Var.S1().m0(G1, o5dVar.blocked_my_stories_from, false);
                return;
        }
    }
}
