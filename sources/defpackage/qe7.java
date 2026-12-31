package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
public final class qe7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final long c;
    public final long d;
    public final Object e;

    public qe7(Object obj, boolean z, long j, long j2, byte b) {
        this.a = b;
        this.e = obj;
        this.b = z;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        lqb P0;
        boolean z;
        long j;
        switch (this.a) {
            case 0:
                gg7 gg7Var = (gg7) this.e;
                boolean z2 = this.b;
                long j2 = this.c;
                long j3 = this.d;
                if (z2 && (P0 = gg7Var.P0(j2)) != null) {
                    int i = P0.flags2;
                    if (j3 != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    P0.flags2 = o3h.b(i, 8388608, z);
                    P0.guard_bot_id = j3;
                    gg7Var.getMessagesStorage().U1(P0, false);
                    ws7 notificationCenter = gg7Var.getNotificationCenter();
                    Boolean bool = Boolean.FALSE;
                    notificationCenter.k(33, P0, 0, bool, bool);
                }
                gg7Var.getNotificationCenter().k(2, 8192);
                return;
            default:
                kt9 kt9Var = (kt9) this.e;
                boolean z3 = this.b;
                long j4 = this.c;
                long j5 = this.d;
                if (kt9Var.l0 == 6) {
                    long j6 = 1000;
                    if (z3) {
                        long j7 = j4 + j5;
                        ArrayList arrayList = kt9Var.Q;
                        ArrayList arrayList2 = kt9Var.P;
                        int size = arrayList2.size() - 1;
                        while (size >= 0) {
                            long longValue = ((Long) arrayList.get(size)).longValue();
                            long j8 = j4 * j6;
                            if (longValue >= j8 && longValue <= j7 * j6) {
                                j = j6;
                                arrayList.set(size, Long.valueOf(Math.max(0L, longValue - j8)));
                            } else {
                                j = j6;
                                ((Bitmap) arrayList2.remove(size)).recycle();
                                arrayList.remove(size);
                            }
                            size--;
                            j6 = j;
                        }
                    }
                    kt9Var.N = j5;
                    kt9Var.W = 0L;
                    kt9Var.S = 0L;
                    kt9Var.T = j5;
                    kt9Var.F(2);
                    kt9Var.l.a0(kt9Var.c0, kt9Var.N * j6, kt9Var.u);
                    return;
                }
                return;
        }
    }
}
