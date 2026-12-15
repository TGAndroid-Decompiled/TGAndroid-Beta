package defpackage;

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
public final class te7 implements Runnable {
    public final byte a;
    public final lj7 b;
    public final long c;
    public final int d;
    public final int e;
    public final boolean f;

    public te7(lj7 lj7Var, long j, int i, int i2, boolean z, byte b) {
        this.a = b;
        this.b = lj7Var;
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
                bm.f3(new te7(this.b, this.c, this.d, this.e, this.f, (byte) 1));
                return;
            default:
                lj7 lj7Var = this.b;
                to6 to6Var = lj7Var.T;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) to6Var.f(j2);
                int i2 = this.e;
                if (dialog != null) {
                    int i3 = dialog.unread_count;
                    int i4 = this.d;
                    if (i4 != 0 && i2 < dialog.top_message) {
                        int max = Math.max(i3 - i4, 0);
                        dialog.unread_count = max;
                        if (i2 != Integer.MIN_VALUE && max > (i = dialog.top_message - i2)) {
                            dialog.unread_count = i;
                        }
                    } else {
                        dialog.unread_count = 0;
                    }
                    boolean z = dialog.unread_mark;
                    if (z) {
                        dialog.unread_mark = false;
                        lj7Var.getMessagesStorage().K1(dialog.id, false);
                    }
                    if ((i3 != 0 || z) && dialog.unread_count == 0) {
                        j = j2;
                        lj7Var.p2(j, 0L, null);
                        if (lj7Var.l0()) {
                            lj7Var.i5(null);
                            lj7Var.getNotificationCenter().k(3, new Object[0]);
                        }
                    } else {
                        j = j2;
                    }
                    lj7Var.getNotificationCenter().k(2, 256);
                } else {
                    j = j2;
                }
                long j3 = j;
                if (!this.f) {
                    lj7Var.getNotificationsController().L(null, j3, 0, i2, false);
                    LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                    longSparseIntArray.put(j3, 0);
                    lj7Var.getNotificationsController().J(longSparseIntArray);
                    return;
                }
                lj7Var.getNotificationsController().L(null, j3, 0, i2, true);
                LongSparseIntArray longSparseIntArray2 = new LongSparseIntArray(1);
                longSparseIntArray2.put(j3, -1);
                lj7Var.getNotificationsController().J(longSparseIntArray2);
                return;
        }
    }
}
