package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class fa7 implements Runnable {
    public final byte a = 1;
    public final ef7 b;
    public final long c;
    public final int d;
    public final long e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public fa7(ef7 ef7Var, ArrayList arrayList, long j, TLRPC.updates_ChannelDifference updates_channeldifference, TLRPC.Chat chat, ik6 ik6Var, int i, long j2) {
        this.b = ef7Var;
        this.f = arrayList;
        this.c = j;
        this.h = updates_channeldifference;
        this.n = chat;
        this.r = ik6Var;
        this.d = i;
        this.e = j2;
    }

    @Override
    public final void run() {
        int i = 0;
        switch (this.a) {
            case 0:
                ef7 ef7Var = this.b;
                boolean[] zArr = (boolean[]) this.f;
                uh7 uh7Var = (uh7) this.h;
                long j = this.c;
                ?? r8 = (Runnable[]) this.n;
                long j2 = this.e;
                int i2 = this.d;
                te7 te7Var = (te7) this.r;
                if (!zArr[0]) {
                    hl.d3(new qe(ef7Var, zArr, uh7Var.P(j), r8, j2, i2, te7Var, (byte) 3));
                    return;
                }
                return;
            default:
                ef7 ef7Var2 = this.b;
                ArrayList arrayList = (ArrayList) this.f;
                long j3 = this.c;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) this.h;
                TLRPC.Chat chat = (TLRPC.Chat) this.n;
                ik6 ik6Var = (ik6) this.r;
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
                        long[] c2 = ef7Var2.getMessagesStorage().c2(tL_updateMessageID.random_id, -j3, null, tL_updateMessageID.id, 0, -1, 0);
                        if (c2 != null) {
                            sparseArray.put(tL_updateMessageID.id, c2);
                        }
                        i = i4;
                        arrayList = arrayList2;
                    }
                    if (sparseArray.size() != 0) {
                        hl.d3(new wb7(ef7Var2, sparseArray, (byte) 1));
                    }
                }
                Utilities.d.c(new qc7(ef7Var2, updates_channeldifference, j3, chat, ik6Var, i3, j4));
                return;
        }
    }

    public fa7(ef7 ef7Var, boolean[] zArr, uh7 uh7Var, long j, Runnable[] runnableArr, long j2, int i, te7 te7Var) {
        this.b = ef7Var;
        this.f = zArr;
        this.h = uh7Var;
        this.c = j;
        this.n = runnableArr;
        this.e = j2;
        this.d = i;
        this.r = te7Var;
    }
}
