package defpackage;

import org.telegram.messenger.support.LongSparseIntArray;
public final class al7 implements Runnable {
    public final byte a;
    public final kq7 b;
    public final ldc c;

    public al7(kq7 kq7Var, ldc ldcVar, byte b) {
        this.a = b;
        this.b = kq7Var;
        this.c = ldcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ldc ldcVar = this.c;
        kq7 kq7Var = this.b;
        switch (b) {
            case 0:
                an.h3(new al7(kq7Var, ldcVar, (byte) 1));
                return;
            default:
                long F1 = vh7.F1(ldcVar.peer_id);
                boolean z = ldcVar.blocked;
                LongSparseIntArray longSparseIntArray = kq7Var.C0;
                if (z) {
                    if (longSparseIntArray.indexOfKey(F1) < 0) {
                        longSparseIntArray.put(F1, 1);
                    }
                } else {
                    longSparseIntArray.delete(F1);
                }
                kq7Var.getNotificationCenter().k(46, new Object[0]);
                kq7Var.S1().m0(F1, ldcVar.blocked_my_stories_from, false);
                return;
        }
    }
}
