package defpackage;

import android.util.LongSparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class a37 extends rf0 {
    public static final a37[] b = new a37[4];
    public final LongSparseArray a;

    public a37(int i) {
        super(i);
        this.a = new LongSparseArray();
    }

    public static a37 a(int i) {
        a37 a37Var;
        a37[] a37VarArr = b;
        a37 a37Var2 = a37VarArr[i];
        if (a37Var2 == null) {
            synchronized (a37.class) {
                a37Var = a37VarArr[i];
                if (a37Var == null) {
                    a37Var = new a37(i);
                    a37VarArr[i] = a37Var;
                }
            }
            return a37Var;
        }
        return a37Var2;
    }

    public final void b(TL_update.TL_updatePendingJoinRequests tL_updatePendingJoinRequests) {
        long j = -a77.B1(tL_updatePendingJoinRequests.peer);
        this.a.put(j, null);
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        if (N0 != null) {
            N0.requests_pending = tL_updatePendingJoinRequests.requests_pending;
            N0.recent_requesters = tL_updatePendingJoinRequests.recent_requesters;
            N0.flags |= 131072;
            getMessagesStorage().P1(N0, false);
            lq7 notificationCenter = getNotificationCenter();
            Boolean bool = Boolean.FALSE;
            notificationCenter.k(lq7.T, N0, 0, bool, bool);
        }
    }
}
