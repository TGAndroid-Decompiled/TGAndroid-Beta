package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class gb7 implements Runnable {
    public final byte a = 1;
    public final fg7 b;
    public final long c;
    public final int d;
    public final long e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public gb7(fg7 fg7Var, ArrayList arrayList, long j, TLRPC.updates_ChannelDifference updates_channeldifference, TLRPC.Chat chat, gl6 gl6Var, int i, long j2) {
        this.b = fg7Var;
        this.f = arrayList;
        this.c = j;
        this.h = updates_channeldifference;
        this.n = chat;
        this.r = gl6Var;
        this.d = i;
        this.e = j2;
    }

    @Override
    public final void run() {
        int i = 0;
        switch (this.a) {
            case 0:
                fg7 fg7Var = this.b;
                boolean[] zArr = (boolean[]) this.f;
                vi7 vi7Var = (vi7) this.h;
                long j = this.c;
                ?? r8 = (Runnable[]) this.n;
                long j2 = this.e;
                int i2 = this.d;
                uf7 uf7Var = (uf7) this.r;
                if (!zArr[0]) {
                    gl.d3(new pe(fg7Var, zArr, vi7Var.P(j), r8, j2, i2, uf7Var, (byte) 3));
                    return;
                }
                return;
            default:
                fg7 fg7Var2 = this.b;
                ArrayList arrayList = (ArrayList) this.f;
                long j3 = this.c;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) this.h;
                TLRPC.Chat chat = (TLRPC.Chat) this.n;
                gl6 gl6Var = (gl6) this.r;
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
                        long[] c2 = fg7Var2.getMessagesStorage().c2(tL_updateMessageID.random_id, -j3, null, tL_updateMessageID.id, 0, -1, 0);
                        if (c2 != null) {
                            sparseArray.put(tL_updateMessageID.id, c2);
                        }
                        i = i4;
                        arrayList = arrayList2;
                    }
                    if (sparseArray.size() != 0) {
                        gl.d3(new xc7(fg7Var2, sparseArray, (byte) 1));
                    }
                }
                Utilities.d.c(new rd7(fg7Var2, updates_channeldifference, j3, chat, gl6Var, i3, j4));
                return;
        }
    }

    public gb7(fg7 fg7Var, boolean[] zArr, vi7 vi7Var, long j, Runnable[] runnableArr, long j2, int i, uf7 uf7Var) {
        this.b = fg7Var;
        this.f = zArr;
        this.h = vi7Var;
        this.c = j;
        this.n = runnableArr;
        this.e = j2;
        this.d = i;
        this.r = uf7Var;
    }
}
