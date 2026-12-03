package defpackage;

import android.util.LongSparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class r47 extends og0 {
    public static final r47[] b = new r47[4];
    public final LongSparseArray a;

    public r47(int i) {
        super(i);
        this.a = new LongSparseArray();
    }

    public static r47 a(int i) {
        r47 r47Var;
        r47[] r47VarArr = b;
        r47 r47Var2 = r47VarArr[i];
        if (r47Var2 == null) {
            synchronized (r47.class) {
                r47Var = r47VarArr[i];
                if (r47Var == null) {
                    r47Var = new r47(i);
                    r47VarArr[i] = r47Var;
                }
            }
            return r47Var;
        }
        return r47Var2;
    }

    public final void b(TL_update.TL_updatePendingJoinRequests tL_updatePendingJoinRequests) {
        long j = -s87.B1(tL_updatePendingJoinRequests.peer);
        this.a.put(j, null);
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        if (N0 != null) {
            N0.requests_pending = tL_updatePendingJoinRequests.requests_pending;
            N0.recent_requesters = tL_updatePendingJoinRequests.recent_requesters;
            N0.flags |= 131072;
            getMessagesStorage().P1(N0, false);
            ds7 notificationCenter = getNotificationCenter();
            Boolean bool = Boolean.FALSE;
            notificationCenter.k(ds7.T, N0, 0, bool, bool);
        }
    }
}
