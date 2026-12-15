package defpackage;

import android.util.LongSparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class a77 extends zg0 {
    public static final a77[] b = new a77[4];
    public final LongSparseArray a;

    public a77(int i) {
        super(i);
        this.a = new LongSparseArray();
    }

    public static a77 a(int i) {
        a77 a77Var;
        a77[] a77VarArr = b;
        a77 a77Var2 = a77VarArr[i];
        if (a77Var2 == null) {
            synchronized (a77.class) {
                a77Var = a77VarArr[i];
                if (a77Var == null) {
                    a77Var = new a77(i);
                    a77VarArr[i] = a77Var;
                }
            }
            return a77Var;
        }
        return a77Var2;
    }

    public final void b(TL_update.TL_updatePendingJoinRequests tL_updatePendingJoinRequests) {
        long j = -bb7.C1(tL_updatePendingJoinRequests.peer);
        this.a.put(j, null);
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        if (N0 != null) {
            N0.requests_pending = tL_updatePendingJoinRequests.requests_pending;
            N0.recent_requesters = tL_updatePendingJoinRequests.recent_requesters;
            N0.flags |= 131072;
            getMessagesStorage().S1(N0, false);
            sv7 notificationCenter = getNotificationCenter();
            Boolean bool = Boolean.FALSE;
            notificationCenter.k(sv7.V, N0, 0, bool, bool);
        }
    }
}
