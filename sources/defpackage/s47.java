package defpackage;

import android.util.LongSparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class s47 extends og0 {
    public static final s47[] b = new s47[4];
    public final LongSparseArray a;

    public s47(int i) {
        super(i);
        this.a = new LongSparseArray();
    }

    public static s47 a(int i) {
        s47 s47Var;
        s47[] s47VarArr = b;
        s47 s47Var2 = s47VarArr[i];
        if (s47Var2 == null) {
            synchronized (s47.class) {
                s47Var = s47VarArr[i];
                if (s47Var == null) {
                    s47Var = new s47(i);
                    s47VarArr[i] = s47Var;
                }
            }
            return s47Var;
        }
        return s47Var2;
    }

    public final void b(TL_update.TL_updatePendingJoinRequests tL_updatePendingJoinRequests) {
        long j = -t87.B1(tL_updatePendingJoinRequests.peer);
        this.a.put(j, null);
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        if (N0 != null) {
            N0.requests_pending = tL_updatePendingJoinRequests.requests_pending;
            N0.recent_requesters = tL_updatePendingJoinRequests.recent_requesters;
            N0.flags |= 131072;
            getMessagesStorage().P1(N0, false);
            es7 notificationCenter = getNotificationCenter();
            Boolean bool = Boolean.FALSE;
            notificationCenter.k(es7.T, N0, 0, bool, bool);
        }
    }
}
