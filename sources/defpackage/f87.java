package defpackage;

import android.util.LongSparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class f87 extends zg0 {
    public static final f87[] b = new f87[4];
    public final LongSparseArray a;

    public f87(int i) {
        super(i);
        this.a = new LongSparseArray();
    }

    public static f87 a(int i) {
        f87 f87Var;
        f87[] f87VarArr = b;
        f87 f87Var2 = f87VarArr[i];
        if (f87Var2 == null) {
            synchronized (f87.class) {
                f87Var = f87VarArr[i];
                if (f87Var == null) {
                    f87Var = new f87(i);
                    f87VarArr[i] = f87Var;
                }
            }
            return f87Var;
        }
        return f87Var2;
    }

    public final void b(TL_update.TL_updatePendingJoinRequests tL_updatePendingJoinRequests) {
        long j = -fc7.F1(tL_updatePendingJoinRequests.peer);
        this.a.put(j, null);
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        if (N0 != null) {
            N0.requests_pending = tL_updatePendingJoinRequests.requests_pending;
            N0.recent_requesters = tL_updatePendingJoinRequests.recent_requesters;
            N0.flags |= 131072;
            getMessagesStorage().S1(N0, false);
            xw7 notificationCenter = getNotificationCenter();
            Boolean bool = Boolean.FALSE;
            notificationCenter.k(xw7.V, N0, 0, bool, bool);
        }
    }
}
