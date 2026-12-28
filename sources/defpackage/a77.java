package defpackage;

import android.util.LongSparseArray;
public final class a77 extends ph0 {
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

    public final void b(swc swcVar) {
        long j = -xa7.G1(swcVar.peer);
        this.a.put(j, null);
        vub P0 = getMessagesController().P0(j);
        if (P0 != null) {
            P0.requests_pending = swcVar.requests_pending;
            P0.recent_requesters = swcVar.recent_requesters;
            P0.flags |= 131072;
            getMessagesStorage().T1(P0, false);
            yv7 notificationCenter = getNotificationCenter();
            Boolean bool = Boolean.FALSE;
            notificationCenter.k(yv7.V, P0, 0, bool, bool);
        }
    }
}
