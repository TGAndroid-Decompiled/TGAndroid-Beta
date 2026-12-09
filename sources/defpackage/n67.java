package defpackage;

import android.util.LongSparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class n67 extends zg0 {
    public static final n67[] b = new n67[4];
    public final LongSparseArray a;

    public n67(int i) {
        super(i);
        this.a = new LongSparseArray();
    }

    public static n67 a(int i) {
        n67 n67Var;
        n67[] n67VarArr = b;
        n67 n67Var2 = n67VarArr[i];
        if (n67Var2 == null) {
            synchronized (n67.class) {
                n67Var = n67VarArr[i];
                if (n67Var == null) {
                    n67Var = new n67(i);
                    n67VarArr[i] = n67Var;
                }
            }
            return n67Var;
        }
        return n67Var2;
    }

    public final void b(TL_update.TL_updatePendingJoinRequests tL_updatePendingJoinRequests) {
        long j = -pa7.C1(tL_updatePendingJoinRequests.peer);
        this.a.put(j, null);
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        if (N0 != null) {
            N0.requests_pending = tL_updatePendingJoinRequests.requests_pending;
            N0.recent_requesters = tL_updatePendingJoinRequests.recent_requesters;
            N0.flags |= 131072;
            getMessagesStorage().Q1(N0, false);
            dv7 notificationCenter = getNotificationCenter();
            Boolean bool = Boolean.FALSE;
            notificationCenter.k(dv7.V, N0, 0, bool, bool);
        }
    }
}
