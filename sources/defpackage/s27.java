package defpackage;

import android.util.LongSparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class s27 extends rg0 {
    public static final s27[] b = new s27[4];
    public final LongSparseArray a;

    public s27(int i) {
        super(i);
        this.a = new LongSparseArray();
    }

    public static s27 a(int i) {
        s27 s27Var;
        s27[] s27VarArr = b;
        s27 s27Var2 = s27VarArr[i];
        if (s27Var2 == null) {
            synchronized (s27.class) {
                s27Var = s27VarArr[i];
                if (s27Var == null) {
                    s27Var = new s27(i);
                    s27VarArr[i] = s27Var;
                }
            }
            return s27Var;
        }
        return s27Var2;
    }

    public final void b(TL_update.TL_updatePendingJoinRequests tL_updatePendingJoinRequests) {
        long j = -s67.B1(tL_updatePendingJoinRequests.peer);
        this.a.put(j, null);
        TLRPC.ChatFull O0 = getMessagesController().O0(j);
        if (O0 != null) {
            O0.requests_pending = tL_updatePendingJoinRequests.requests_pending;
            O0.recent_requesters = tL_updatePendingJoinRequests.recent_requesters;
            O0.flags |= 131072;
            getMessagesStorage().P1(O0, false);
            op7 notificationCenter = getNotificationCenter();
            Boolean bool = Boolean.FALSE;
            notificationCenter.k(op7.T, O0, 0, bool, bool);
        }
    }
}
