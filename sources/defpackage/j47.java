package defpackage;

import android.util.LongSparseArray;
public final class j47 extends jh0 {
    public static final j47[] b = new j47[4];
    public final LongSparseArray a;

    public j47(int i) {
        super(i);
        this.a = new LongSparseArray();
    }

    public static j47 a(int i) {
        j47 j47Var;
        j47[] j47VarArr = b;
        j47 j47Var2 = j47VarArr[i];
        if (j47Var2 == null) {
            synchronized (j47.class) {
                j47Var = j47VarArr[i];
                if (j47Var == null) {
                    j47Var = new j47(i);
                    j47VarArr[i] = j47Var;
                }
            }
            return j47Var;
        }
        return j47Var2;
    }

    public final void b(t5d t5dVar) {
        long j = -z77.G1(t5dVar.peer);
        this.a.put(j, null);
        lqb P0 = getMessagesController().P0(j);
        if (P0 != null) {
            P0.requests_pending = t5dVar.requests_pending;
            P0.recent_requesters = t5dVar.recent_requesters;
            P0.flags |= 131072;
            getMessagesStorage().U1(P0, false);
            ws7 notificationCenter = getNotificationCenter();
            Boolean bool = Boolean.FALSE;
            notificationCenter.k(ws7.V, P0, 0, bool, bool);
        }
    }
}
