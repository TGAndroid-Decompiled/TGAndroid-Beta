package defpackage;

import org.telegram.messenger.support.LongSparseIntArray;
public final class ff7 implements Runnable {
    public final byte a;
    public final mk7 b;
    public final gzc c;

    public ff7(mk7 mk7Var, gzc gzcVar, byte b) {
        this.a = b;
        this.b = mk7Var;
        this.c = gzcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gzc gzcVar = this.c;
        mk7 mk7Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new ff7(mk7Var, gzcVar, (byte) 1));
                return;
            default:
                long G1 = dc7.G1(gzcVar.peer_id);
                boolean z = gzcVar.blocked;
                LongSparseIntArray longSparseIntArray = mk7Var.C0;
                if (z) {
                    if (longSparseIntArray.indexOfKey(G1) < 0) {
                        longSparseIntArray.put(G1, 1);
                    }
                } else {
                    longSparseIntArray.delete(G1);
                }
                mk7Var.getNotificationCenter().k(46, new Object[0]);
                mk7Var.S1().m0(G1, gzcVar.blocked_my_stories_from, false);
                return;
        }
    }
}
