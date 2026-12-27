package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class oo7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final long c;
    public final long d;
    public final Object e;

    public oo7(Object obj, boolean z, long j, long j2, byte b) {
        this.a = b;
        this.e = obj;
        this.b = z;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        TLRPC.ChatFull P0;
        boolean z;
        long j;
        switch (this.a) {
            case 0:
                kq7 kq7Var = (kq7) this.e;
                boolean z2 = this.b;
                long j2 = this.c;
                long j3 = this.d;
                if (z2 && (P0 = kq7Var.P0(j2)) != null) {
                    int i = P0.flags2;
                    if (j3 != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    P0.flags2 = e1g.b(i, 8388608, z);
                    P0.guard_bot_id = j3;
                    kq7Var.getMessagesStorage().T1(P0, false);
                    e38 notificationCenter = kq7Var.getNotificationCenter();
                    Boolean bool = Boolean.FALSE;
                    notificationCenter.k(33, P0, 0, bool, bool);
                }
                kq7Var.getNotificationCenter().k(2, 8192);
                return;
            default:
                y6a y6aVar = (y6a) this.e;
                boolean z3 = this.b;
                long j4 = this.c;
                long j5 = this.d;
                if (y6aVar.l0 == 6) {
                    long j6 = 1000;
                    if (z3) {
                        long j7 = j4 + j5;
                        ArrayList arrayList = y6aVar.Q;
                        ArrayList arrayList2 = y6aVar.P;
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
                    y6aVar.N = j5;
                    y6aVar.W = 0L;
                    y6aVar.S = 0L;
                    y6aVar.T = j5;
                    y6aVar.F(2);
                    y6aVar.l.a0(y6aVar.c0, y6aVar.N * j6, y6aVar.u);
                    return;
                }
                return;
        }
    }
}
