package defpackage;

import android.util.LongSparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class ge7 extends li0 {
    public static final ge7[] b = new ge7[4];
    public final LongSparseArray a;

    public ge7(int i) {
        super(i);
        this.a = new LongSparseArray();
    }

    public static ge7 a(int i) {
        ge7 ge7Var;
        ge7[] ge7VarArr = b;
        ge7 ge7Var2 = ge7VarArr[i];
        if (ge7Var2 == null) {
            synchronized (ge7.class) {
                ge7Var = ge7VarArr[i];
                if (ge7Var == null) {
                    ge7Var = new ge7(i);
                    ge7VarArr[i] = ge7Var;
                }
            }
            return ge7Var;
        }
        return ge7Var2;
    }

    public final void b(TL_update.TL_updatePendingJoinRequests tL_updatePendingJoinRequests) {
        long j = -fi7.F1(tL_updatePendingJoinRequests.peer);
        this.a.put(j, null);
        TLRPC.ChatFull O0 = getMessagesController().O0(j);
        if (O0 != null) {
            O0.requests_pending = tL_updatePendingJoinRequests.requests_pending;
            O0.recent_requesters = tL_updatePendingJoinRequests.recent_requesters;
            O0.flags |= 131072;
            getMessagesStorage().S1(O0, false);
            j38 notificationCenter = getNotificationCenter();
            Boolean bool = Boolean.FALSE;
            notificationCenter.k(j38.V, O0, 0, bool, bool);
        }
    }
}
