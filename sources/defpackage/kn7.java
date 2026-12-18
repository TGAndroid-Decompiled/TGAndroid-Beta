package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class kn7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final long c;
    public final long d;
    public final Object e;

    public kn7(Object obj, boolean z, long j, long j2, byte b) {
        this.a = b;
        this.e = obj;
        this.b = z;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        TLRPC.ChatFull N0;
        boolean z;
        long j;
        switch (this.a) {
            case 0:
                ep7 ep7Var = (ep7) this.e;
                boolean z2 = this.b;
                long j2 = this.c;
                long j3 = this.d;
                if (z2 && (N0 = ep7Var.N0(j2)) != null) {
                    int i = N0.flags2;
                    if (j3 != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    N0.flags2 = dfe.b(i, 8388608, z);
                    N0.guard_bot_id = j3;
                    ep7Var.getMessagesStorage().S1(N0, false);
                    v18 notificationCenter = ep7Var.getNotificationCenter();
                    Boolean bool = Boolean.FALSE;
                    notificationCenter.k(33, N0, 0, bool, bool);
                }
                ep7Var.getNotificationCenter().k(2, 8192);
                return;
            default:
                r5a r5aVar = (r5a) this.e;
                boolean z3 = this.b;
                long j4 = this.c;
                long j5 = this.d;
                if (r5aVar.k0 == 6) {
                    long j6 = 1000;
                    if (z3) {
                        long j7 = j4 + j5;
                        ArrayList arrayList = r5aVar.Q;
                        ArrayList arrayList2 = r5aVar.P;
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
                    r5aVar.N = j5;
                    r5aVar.W = 0L;
                    r5aVar.S = 0L;
                    r5aVar.T = j5;
                    r5aVar.D(2);
                    r5aVar.l.Y(r5aVar.c0, r5aVar.N * j6, r5aVar.u);
                    return;
                }
                return;
        }
    }
}
