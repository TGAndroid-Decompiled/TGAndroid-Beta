package defpackage;

import android.util.LongSparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class b67 extends zg0 {
    public static final b67[] b = new b67[4];
    public final LongSparseArray a;

    public b67(int i) {
        super(i);
        this.a = new LongSparseArray();
    }

    public static b67 a(int i) {
        b67 b67Var;
        b67[] b67VarArr = b;
        b67 b67Var2 = b67VarArr[i];
        if (b67Var2 == null) {
            synchronized (b67.class) {
                b67Var = b67VarArr[i];
                if (b67Var == null) {
                    b67Var = new b67(i);
                    b67VarArr[i] = b67Var;
                }
            }
            return b67Var;
        }
        return b67Var2;
    }

    public final void b(TL_update.TL_updatePendingJoinRequests tL_updatePendingJoinRequests) {
        long j = -ca7.C1(tL_updatePendingJoinRequests.peer);
        this.a.put(j, null);
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        if (N0 != null) {
            N0.requests_pending = tL_updatePendingJoinRequests.requests_pending;
            N0.recent_requesters = tL_updatePendingJoinRequests.recent_requesters;
            N0.flags |= 131072;
            getMessagesStorage().Q1(N0, false);
            ru7 notificationCenter = getNotificationCenter();
            Boolean bool = Boolean.FALSE;
            notificationCenter.k(ru7.V, N0, 0, bool, bool);
        }
    }
}
