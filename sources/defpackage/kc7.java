package defpackage;

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
public final class kc7 implements Runnable {
    public final byte a;
    public final ah7 b;
    public final long c;
    public final int d;
    public final int e;
    public final boolean f;

    public kc7(ah7 ah7Var, long j, int i, int i2, boolean z, byte b) {
        this.a = b;
        this.b = ah7Var;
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
                pl.e3(new kc7(this.b, this.c, this.d, this.e, this.f, (byte) 1));
                return;
            default:
                ah7 ah7Var = this.b;
                bm6 bm6Var = ah7Var.T;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) bm6Var.f(j2);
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
                        ah7Var.getMessagesStorage().I1(dialog.id, false);
                    }
                    if ((i3 != 0 || z) && dialog.unread_count == 0) {
                        j = j2;
                        ah7Var.p2(j, 0L, null);
                        if (ah7Var.l0()) {
                            ah7Var.i5(null);
                            ah7Var.getNotificationCenter().k(3, new Object[0]);
                        }
                    } else {
                        j = j2;
                    }
                    ah7Var.getNotificationCenter().k(2, 256);
                } else {
                    j = j2;
                }
                long j3 = j;
                if (!this.f) {
                    ah7Var.getNotificationsController().L(null, j3, 0, i2, false);
                    LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                    longSparseIntArray.put(j3, 0);
                    ah7Var.getNotificationsController().J(longSparseIntArray);
                    return;
                }
                ah7Var.getNotificationsController().L(null, j3, 0, i2, true);
                LongSparseIntArray longSparseIntArray2 = new LongSparseIntArray(1);
                longSparseIntArray2.put(j3, -1);
                ah7Var.getNotificationsController().J(longSparseIntArray2);
                return;
        }
    }
}
