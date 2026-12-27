package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class gl7 implements Runnable {
    public final byte a = 1;
    public final kq7 b;
    public final long c;
    public final int d;
    public final long e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public gl7(kq7 kq7Var, ArrayList arrayList, long j, TLRPC.updates_ChannelDifference updates_channeldifference, TLRPC.Chat chat, fv6 fv6Var, int i, long j2) {
        this.b = kq7Var;
        this.f = arrayList;
        this.c = j;
        this.h = updates_channeldifference;
        this.n = chat;
        this.r = fv6Var;
        this.d = i;
        this.e = j2;
    }

    @Override
    public final void run() {
        int i = 0;
        switch (this.a) {
            case 0:
                kq7 kq7Var = this.b;
                boolean[] zArr = (boolean[]) this.f;
                at7 at7Var = (at7) this.h;
                long j = this.c;
                ?? r8 = (Runnable[]) this.n;
                long j2 = this.e;
                int i2 = this.d;
                zp7 zp7Var = (zp7) this.r;
                if (!zArr[0]) {
                    an.h3(new lg(kq7Var, zArr, at7Var.Q(j), r8, j2, i2, zp7Var, (byte) 3));
                    return;
                }
                return;
            default:
                kq7 kq7Var2 = this.b;
                ArrayList arrayList = (ArrayList) this.f;
                long j3 = this.c;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) this.h;
                TLRPC.Chat chat = (TLRPC.Chat) this.n;
                fv6 fv6Var = (fv6) this.r;
                int i3 = this.d;
                long j4 = this.e;
                if (!arrayList.isEmpty()) {
                    SparseArray sparseArray = new SparseArray();
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        int i4 = i + 1;
                        scc sccVar = (scc) obj;
                        ArrayList arrayList2 = arrayList;
                        long[] g2 = kq7Var2.getMessagesStorage().g2(sccVar.random_id, -j3, null, sccVar.id, 0, -1, 0);
                        if (g2 != null) {
                            sparseArray.put(sccVar.id, g2);
                        }
                        i = i4;
                        arrayList = arrayList2;
                    }
                    if (sparseArray.size() != 0) {
                        an.h3(new cm7(kq7Var2, sparseArray, (byte) 1));
                    }
                }
                Utilities.d.b(new hn7(kq7Var2, updates_channeldifference, j3, chat, fv6Var, i3, j4));
                return;
        }
    }

    public gl7(kq7 kq7Var, boolean[] zArr, at7 at7Var, long j, Runnable[] runnableArr, long j2, int i, zp7 zp7Var) {
        this.b = kq7Var;
        this.f = zArr;
        this.h = at7Var;
        this.c = j;
        this.n = runnableArr;
        this.e = j2;
        this.d = i;
        this.r = zp7Var;
    }
}
