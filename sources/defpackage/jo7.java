package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class jo7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final long c;
    public final long d;
    public final Object e;

    public jo7(Object obj, boolean z, long j, long j2, byte b) {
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
                cq7 cq7Var = (cq7) this.e;
                boolean z2 = this.b;
                long j2 = this.c;
                long j3 = this.d;
                if (z2 && (P0 = cq7Var.P0(j2)) != null) {
                    int i = P0.flags2;
                    if (j3 != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    P0.flags2 = pge.b(i, 8388608, z);
                    P0.guard_bot_id = j3;
                    cq7Var.getMessagesStorage().S1(P0, false);
                    v28 notificationCenter = cq7Var.getNotificationCenter();
                    Boolean bool = Boolean.FALSE;
                    notificationCenter.k(33, P0, 0, bool, bool);
                }
                cq7Var.getNotificationCenter().k(2, 8192);
                return;
            default:
                f6a f6aVar = (f6a) this.e;
                boolean z3 = this.b;
                long j4 = this.c;
                long j5 = this.d;
                if (f6aVar.l0 == 6) {
                    long j6 = 1000;
                    if (z3) {
                        long j7 = j4 + j5;
                        ArrayList arrayList = f6aVar.Q;
                        ArrayList arrayList2 = f6aVar.P;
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
                    f6aVar.N = j5;
                    f6aVar.W = 0L;
                    f6aVar.S = 0L;
                    f6aVar.T = j5;
                    f6aVar.F(2);
                    f6aVar.l.a0(f6aVar.c0, f6aVar.N * j6, f6aVar.u);
                    return;
                }
                return;
        }
    }
}
