package defpackage;

import org.telegram.messenger.support.LongSparseIntArray;
public final class tf7 implements Runnable {
    public final byte a;
    public final mk7 b;
    public final long c;
    public final int d;
    public final int e;
    public final boolean f;

    public tf7(mk7 mk7Var, long j, int i, int i2, boolean z, byte b) {
        this.a = b;
        this.b = mk7Var;
        this.c = j;
        this.d = i;
        this.e = i2;
        this.f = z;
    }

    @Override
    public final void run() {
        long j;
        int i;
        switch (this.a) {
            case 0:
                nm.h3(new tf7(this.b, this.c, this.d, this.e, this.f, (byte) 1));
                return;
            default:
                mk7 mk7Var = this.b;
                sp6 sp6Var = mk7Var.W;
                long j2 = this.c;
                g0c g0cVar = (g0c) sp6Var.f(j2);
                int i2 = this.e;
                if (g0cVar != null) {
                    int i3 = g0cVar.unread_count;
                    int i4 = this.d;
                    if (i4 != 0 && i2 < g0cVar.top_message) {
                        int max = Math.max(i3 - i4, 0);
                        g0cVar.unread_count = max;
                        if (i2 != Integer.MIN_VALUE && max > (i = g0cVar.top_message - i2)) {
                            g0cVar.unread_count = i;
                        }
                    } else {
                        g0cVar.unread_count = 0;
                    }
                    boolean z = g0cVar.unread_mark;
                    if (z) {
                        g0cVar.unread_mark = false;
                        mk7Var.getMessagesStorage().M1(g0cVar.id, false);
                    }
                    if ((i3 != 0 || z) && g0cVar.unread_count == 0) {
                        j = j2;
                        mk7Var.t2(j, 0L, null);
                        if (mk7Var.m0()) {
                            mk7Var.m5(null);
                            mk7Var.getNotificationCenter().k(3, new Object[0]);
                        }
                    } else {
                        j = j2;
                    }
                    mk7Var.getNotificationCenter().k(2, 256);
                } else {
                    j = j2;
                }
                long j3 = j;
                if (!this.f) {
                    mk7Var.getNotificationsController().L(null, j3, 0, i2, false);
                    LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                    longSparseIntArray.put(j3, 0);
                    mk7Var.getNotificationsController().J(longSparseIntArray);
                    return;
                }
                mk7Var.getNotificationsController().L(null, j3, 0, i2, true);
                LongSparseIntArray longSparseIntArray2 = new LongSparseIntArray(1);
                longSparseIntArray2.put(j3, -1);
                mk7Var.getNotificationsController().J(longSparseIntArray2);
                return;
        }
    }
}
