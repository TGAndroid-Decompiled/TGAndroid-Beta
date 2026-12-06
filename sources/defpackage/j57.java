package defpackage;

import android.util.LongSparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class j57 extends ug0 {
    public static final j57[] b = new j57[4];
    public final LongSparseArray a;

    public j57(int i) {
        super(i);
        this.a = new LongSparseArray();
    }

    public static j57 a(int i) {
        j57 j57Var;
        j57[] j57VarArr = b;
        j57 j57Var2 = j57VarArr[i];
        if (j57Var2 == null) {
            synchronized (j57.class) {
                j57Var = j57VarArr[i];
                if (j57Var == null) {
                    j57Var = new j57(i);
                    j57VarArr[i] = j57Var;
                }
            }
            return j57Var;
        }
        return j57Var2;
    }

    public final void b(TL_update.TL_updatePendingJoinRequests tL_updatePendingJoinRequests) {
        long j = -k97.C1(tL_updatePendingJoinRequests.peer);
        this.a.put(j, null);
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        if (N0 != null) {
            N0.requests_pending = tL_updatePendingJoinRequests.requests_pending;
            N0.recent_requesters = tL_updatePendingJoinRequests.recent_requesters;
            N0.flags |= 131072;
            getMessagesStorage().Q1(N0, false);
            yt7 notificationCenter = getNotificationCenter();
            Boolean bool = Boolean.FALSE;
            notificationCenter.k(yt7.V, N0, 0, bool, bool);
        }
    }
}
