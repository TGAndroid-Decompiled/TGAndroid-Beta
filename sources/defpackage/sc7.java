package defpackage;

import android.util.LongSparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class sc7 extends kh0 {
    public static final sc7[] b = new sc7[4];
    public final LongSparseArray a;

    public sc7(int i) {
        super(i);
        this.a = new LongSparseArray();
    }

    public static sc7 a(int i) {
        sc7 sc7Var;
        sc7[] sc7VarArr = b;
        sc7 sc7Var2 = sc7VarArr[i];
        if (sc7Var2 == null) {
            synchronized (sc7.class) {
                sc7Var = sc7VarArr[i];
                if (sc7Var == null) {
                    sc7Var = new sc7(i);
                    sc7VarArr[i] = sc7Var;
                }
            }
            return sc7Var;
        }
        return sc7Var2;
    }

    public final void b(TL_update.TL_updatePendingJoinRequests tL_updatePendingJoinRequests) {
        long j = -ug7.C1(tL_updatePendingJoinRequests.peer);
        this.a.put(j, null);
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        if (N0 != null) {
            N0.requests_pending = tL_updatePendingJoinRequests.requests_pending;
            N0.recent_requesters = tL_updatePendingJoinRequests.recent_requesters;
            N0.flags |= 131072;
            getMessagesStorage().S1(N0, false);
            v18 notificationCenter = getNotificationCenter();
            Boolean bool = Boolean.FALSE;
            notificationCenter.k(v18.V, N0, 0, bool, bool);
        }
    }
}
