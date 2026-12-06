package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class sc7 implements Runnable {
    public final byte a = 1;
    public final qh7 b;
    public final long c;
    public final int d;
    public final long e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public sc7(qh7 qh7Var, ArrayList arrayList, long j, TLRPC.updates_ChannelDifference updates_channeldifference, TLRPC.Chat chat, qm6 qm6Var, int i, long j2) {
        this.b = qh7Var;
        this.f = arrayList;
        this.c = j;
        this.h = updates_channeldifference;
        this.n = chat;
        this.r = qm6Var;
        this.d = i;
        this.e = j2;
    }

    @Override
    public final void run() {
        int i = 0;
        switch (this.a) {
            case 0:
                qh7 qh7Var = this.b;
                boolean[] zArr = (boolean[]) this.f;
                gk7 gk7Var = (gk7) this.h;
                long j = this.c;
                ?? r8 = (Runnable[]) this.n;
                long j2 = this.e;
                int i2 = this.d;
                fh7 fh7Var = (fh7) this.r;
                if (!zArr[0]) {
                    ul.e3(new ef(qh7Var, zArr, gk7Var.P(j), r8, j2, i2, fh7Var, (byte) 3));
                    return;
                }
                return;
            default:
                qh7 qh7Var2 = this.b;
                ArrayList arrayList = (ArrayList) this.f;
                long j3 = this.c;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) this.h;
                TLRPC.Chat chat = (TLRPC.Chat) this.n;
                qm6 qm6Var = (qm6) this.r;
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
                        long[] d2 = qh7Var2.getMessagesStorage().d2(tL_updateMessageID.random_id, -j3, null, tL_updateMessageID.id, 0, -1, 0);
                        if (d2 != null) {
                            sparseArray.put(tL_updateMessageID.id, d2);
                        }
                        i = i4;
                        arrayList = arrayList2;
                    }
                    if (sparseArray.size() != 0) {
                        ul.e3(new he7(qh7Var2, sparseArray, (byte) 1));
                    }
                }
                Utilities.d.b(new bf7(qh7Var2, updates_channeldifference, j3, chat, qm6Var, i3, j4));
                return;
        }
    }

    public sc7(qh7 qh7Var, boolean[] zArr, gk7 gk7Var, long j, Runnable[] runnableArr, long j2, int i, fh7 fh7Var) {
        this.b = qh7Var;
        this.f = zArr;
        this.h = gk7Var;
        this.c = j;
        this.n = runnableArr;
        this.e = j2;
        this.d = i;
        this.r = fh7Var;
    }
}
