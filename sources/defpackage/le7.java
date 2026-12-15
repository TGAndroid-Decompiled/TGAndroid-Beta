package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class le7 implements Runnable {
    public final byte a = 1;
    public final lj7 b;
    public final long c;
    public final int d;
    public final long e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public le7(lj7 lj7Var, ArrayList arrayList, long j, TLRPC.updates_ChannelDifference updates_channeldifference, TLRPC.Chat chat, to6 to6Var, int i, long j2) {
        this.b = lj7Var;
        this.f = arrayList;
        this.c = j;
        this.h = updates_channeldifference;
        this.n = chat;
        this.r = to6Var;
        this.d = i;
        this.e = j2;
    }

    @Override
    public final void run() {
        int i = 0;
        switch (this.a) {
            case 0:
                lj7 lj7Var = this.b;
                boolean[] zArr = (boolean[]) this.f;
                zl7 zl7Var = (zl7) this.h;
                long j = this.c;
                ?? r8 = (Runnable[]) this.n;
                long j2 = this.e;
                int i2 = this.d;
                zi7 zi7Var = (zi7) this.r;
                if (!zArr[0]) {
                    bm.f3(new lf(lj7Var, zArr, zl7Var.P(j), r8, j2, i2, zi7Var, (byte) 3));
                    return;
                }
                return;
            default:
                lj7 lj7Var2 = this.b;
                ArrayList arrayList = (ArrayList) this.f;
                long j3 = this.c;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) this.h;
                TLRPC.Chat chat = (TLRPC.Chat) this.n;
                to6 to6Var = (to6) this.r;
                int i3 = this.d;
                long j4 = this.e;
                if (!arrayList.isEmpty()) {
                    SparseArray sparseArray = new SparseArray();
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        int i4 = i + 1;
                        TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj;
                        ArrayList arrayList2 = arrayList;
                        long[] f2 = lj7Var2.getMessagesStorage().f2(tL_updateMessageID.random_id, -j3, null, tL_updateMessageID.id, 0, -1, 0);
                        if (f2 != null) {
                            sparseArray.put(tL_updateMessageID.id, f2);
                        }
                        i = i4;
                        arrayList = arrayList2;
                    }
                    if (sparseArray.size() != 0) {
                        bm.f3(new ag7(lj7Var2, sparseArray, (byte) 1));
                    }
                }
                Utilities.d.b(new ug7(lj7Var2, updates_channeldifference, j3, chat, to6Var, i3, j4));
                return;
        }
    }

    public le7(lj7 lj7Var, boolean[] zArr, zl7 zl7Var, long j, Runnable[] runnableArr, long j2, int i, zi7 zi7Var) {
        this.b = lj7Var;
        this.f = zArr;
        this.h = zl7Var;
        this.c = j;
        this.n = runnableArr;
        this.e = j2;
        this.d = i;
        this.r = zi7Var;
    }
}
