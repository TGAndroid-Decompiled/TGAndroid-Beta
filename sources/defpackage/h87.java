package defpackage;

import android.util.LongSparseArray;
public final class h87 extends ph0 {
    public static final h87[] b = new h87[4];
    public final LongSparseArray a;

    public h87(int i) {
        super(i);
        this.a = new LongSparseArray();
    }

    public static h87 a(int i) {
        h87 h87Var;
        h87[] h87VarArr = b;
        h87 h87Var2 = h87VarArr[i];
        if (h87Var2 == null) {
            synchronized (h87.class) {
                h87Var = h87VarArr[i];
                if (h87Var == null) {
                    h87Var = new h87(i);
                    h87VarArr[i] = h87Var;
                }
            }
            return h87Var;
        }
        return h87Var2;
    }

    public final void b(lzc lzcVar) {
        long j = -dc7.G1(lzcVar.peer);
        this.a.put(j, null);
        dxb P0 = getMessagesController().P0(j);
        if (P0 != null) {
            P0.requests_pending = lzcVar.requests_pending;
            P0.recent_requesters = lzcVar.recent_requesters;
            P0.flags |= 131072;
            getMessagesStorage().U1(P0, false);
            ex7 notificationCenter = getNotificationCenter();
            Boolean bool = Boolean.FALSE;
            notificationCenter.k(ex7.V, P0, 0, bool, bool);
        }
    }
}
