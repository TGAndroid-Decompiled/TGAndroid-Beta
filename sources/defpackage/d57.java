package defpackage;

import android.util.LongSparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class d57 extends pg0 {
    public static final d57[] b = new d57[4];
    public final LongSparseArray a;

    public d57(int i) {
        super(i);
        this.a = new LongSparseArray();
    }

    public static d57 a(int i) {
        d57 d57Var;
        d57[] d57VarArr = b;
        d57 d57Var2 = d57VarArr[i];
        if (d57Var2 == null) {
            synchronized (d57.class) {
                d57Var = d57VarArr[i];
                if (d57Var == null) {
                    d57Var = new d57(i);
                    d57VarArr[i] = d57Var;
                }
            }
            return d57Var;
        }
        return d57Var2;
    }

    public final void b(TL_update.TL_updatePendingJoinRequests tL_updatePendingJoinRequests) {
        long j = -e97.C1(tL_updatePendingJoinRequests.peer);
        this.a.put(j, null);
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        if (N0 != null) {
            N0.requests_pending = tL_updatePendingJoinRequests.requests_pending;
            N0.recent_requesters = tL_updatePendingJoinRequests.recent_requesters;
            N0.flags |= 131072;
            getMessagesStorage().Q1(N0, false);
            rt7 notificationCenter = getNotificationCenter();
            Boolean bool = Boolean.FALSE;
            notificationCenter.k(rt7.V, N0, 0, bool, bool);
        }
    }
}
