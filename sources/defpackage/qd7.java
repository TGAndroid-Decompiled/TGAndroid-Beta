package defpackage;

import android.util.LongSparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class qd7 extends li0 {
    public static final qd7[] b = new qd7[4];
    public final LongSparseArray a;

    public qd7(int i) {
        super(i);
        this.a = new LongSparseArray();
    }

    public static qd7 a(int i) {
        qd7 qd7Var;
        qd7[] qd7VarArr = b;
        qd7 qd7Var2 = qd7VarArr[i];
        if (qd7Var2 == null) {
            synchronized (qd7.class) {
                qd7Var = qd7VarArr[i];
                if (qd7Var == null) {
                    qd7Var = new qd7(i);
                    qd7VarArr[i] = qd7Var;
                }
            }
            return qd7Var;
        }
        return qd7Var2;
    }

    public final void b(TL_update.TL_updatePendingJoinRequests tL_updatePendingJoinRequests) {
        long j = -qh7.F1(tL_updatePendingJoinRequests.peer);
        this.a.put(j, null);
        TLRPC.ChatFull P0 = getMessagesController().P0(j);
        if (P0 != null) {
            P0.requests_pending = tL_updatePendingJoinRequests.requests_pending;
            P0.recent_requesters = tL_updatePendingJoinRequests.recent_requesters;
            P0.flags |= 131072;
            getMessagesStorage().S1(P0, false);
            v28 notificationCenter = getNotificationCenter();
            Boolean bool = Boolean.FALSE;
            notificationCenter.k(v28.V, P0, 0, bool, bool);
        }
    }
}
