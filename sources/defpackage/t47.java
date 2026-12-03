package defpackage;

import android.util.LongSparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class t47 extends pg0 {
    public static final t47[] b = new t47[4];
    public final LongSparseArray a;

    public t47(int i) {
        super(i);
        this.a = new LongSparseArray();
    }

    public static t47 a(int i) {
        t47 t47Var;
        t47[] t47VarArr = b;
        t47 t47Var2 = t47VarArr[i];
        if (t47Var2 == null) {
            synchronized (t47.class) {
                t47Var = t47VarArr[i];
                if (t47Var == null) {
                    t47Var = new t47(i);
                    t47VarArr[i] = t47Var;
                }
            }
            return t47Var;
        }
        return t47Var2;
    }

    public final void b(TL_update.TL_updatePendingJoinRequests tL_updatePendingJoinRequests) {
        long j = -u87.C1(tL_updatePendingJoinRequests.peer);
        this.a.put(j, null);
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        if (N0 != null) {
            N0.requests_pending = tL_updatePendingJoinRequests.requests_pending;
            N0.recent_requesters = tL_updatePendingJoinRequests.recent_requesters;
            N0.flags |= 131072;
            getMessagesStorage().Q1(N0, false);
            es7 notificationCenter = getNotificationCenter();
            Boolean bool = Boolean.FALSE;
            notificationCenter.k(es7.T, N0, 0, bool, bool);
        }
    }
}
