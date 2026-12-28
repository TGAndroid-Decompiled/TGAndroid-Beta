package defpackage;

import org.telegram.messenger.support.LongSparseIntArray;
public final class me7 implements Runnable {
    public final byte a;
    public final gj7 b;
    public final long c;
    public final int d;
    public final int e;
    public final boolean f;

    public me7(gj7 gj7Var, long j, int i, int i2, boolean z, byte b) {
        this.a = b;
        this.b = gj7Var;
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
                nm.h3(new me7(this.b, this.c, this.d, this.e, this.f, (byte) 1));
                return;
            default:
                gj7 gj7Var = this.b;
                xo6 xo6Var = gj7Var.W;
                long j2 = this.c;
                yxb yxbVar = (yxb) xo6Var.f(j2);
                int i2 = this.e;
                if (yxbVar != null) {
                    int i3 = yxbVar.unread_count;
                    int i4 = this.d;
                    if (i4 != 0 && i2 < yxbVar.top_message) {
                        int max = Math.max(i3 - i4, 0);
                        yxbVar.unread_count = max;
                        if (i2 != Integer.MIN_VALUE && max > (i = yxbVar.top_message - i2)) {
                            yxbVar.unread_count = i;
                        }
                    } else {
                        yxbVar.unread_count = 0;
                    }
                    boolean z = yxbVar.unread_mark;
                    if (z) {
                        yxbVar.unread_mark = false;
                        gj7Var.getMessagesStorage().L1(yxbVar.id, false);
                    }
                    if ((i3 != 0 || z) && yxbVar.unread_count == 0) {
                        j = j2;
                        gj7Var.t2(j, 0L, null);
                        if (gj7Var.m0()) {
                            gj7Var.o5(null);
                            gj7Var.getNotificationCenter().k(3, new Object[0]);
                        }
                    } else {
                        j = j2;
                    }
                    gj7Var.getNotificationCenter().k(2, 256);
                } else {
                    j = j2;
                }
                long j3 = j;
                if (!this.f) {
                    gj7Var.getNotificationsController().L(null, j3, 0, i2, false);
                    LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                    longSparseIntArray.put(j3, 0);
                    gj7Var.getNotificationsController().J(longSparseIntArray);
                    return;
                }
                gj7Var.getNotificationsController().L(null, j3, 0, i2, true);
                LongSparseIntArray longSparseIntArray2 = new LongSparseIntArray(1);
                longSparseIntArray2.put(j3, -1);
                gj7Var.getNotificationsController().J(longSparseIntArray2);
                return;
        }
    }
}
