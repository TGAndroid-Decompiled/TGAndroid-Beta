package defpackage;

import android.util.LongSparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class c77 extends zg0 {
    public static final c77[] b = new c77[4];
    public final LongSparseArray a;

    public c77(int i) {
        super(i);
        this.a = new LongSparseArray();
    }

    public static c77 a(int i) {
        c77 c77Var;
        c77[] c77VarArr = b;
        c77 c77Var2 = c77VarArr[i];
        if (c77Var2 == null) {
            synchronized (c77.class) {
                c77Var = c77VarArr[i];
                if (c77Var == null) {
                    c77Var = new c77(i);
                    c77VarArr[i] = c77Var;
                }
            }
            return c77Var;
        }
        return c77Var2;
    }

    public final void b(TL_update.TL_updatePendingJoinRequests tL_updatePendingJoinRequests) {
        long j = -db7.C1(tL_updatePendingJoinRequests.peer);
        this.a.put(j, null);
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        if (N0 != null) {
            N0.requests_pending = tL_updatePendingJoinRequests.requests_pending;
            N0.recent_requesters = tL_updatePendingJoinRequests.recent_requesters;
            N0.flags |= 131072;
            getMessagesStorage().S1(N0, false);
            uv7 notificationCenter = getNotificationCenter();
            Boolean bool = Boolean.FALSE;
            notificationCenter.k(uv7.V, N0, 0, bool, bool);
        }
    }
}
