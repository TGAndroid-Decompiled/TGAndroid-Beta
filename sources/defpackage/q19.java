package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class q19 {
    public static final q19 c = new q19();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final dig a = new dig((byte) 1);

    public final gy9 a(Class cls) {
        boolean z;
        n94 n94Var;
        gy9 w;
        Class cls2;
        gv5.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        gy9 gy9Var = (gy9) concurrentHashMap.get(cls);
        if (gy9Var == null) {
            Class cls3 = jy9.a;
            n94 n94Var2 = null;
            if (!mx4.class.isAssignableFrom(cls) && (cls2 = jy9.a) != null && !cls2.isAssignableFrom(cls)) {
                qf6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                return null;
            }
            v79 a = ((ao6) this.a.a).a(cls);
            if ((a.d & 2) == 2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (mx4.class.isAssignableFrom(cls)) {
                    w = new x97(jy9.c, o94.a, a.a);
                } else {
                    sgf sgfVar = jy9.b;
                    n94 n94Var3 = o94.b;
                    if (n94Var3 != null) {
                        w = new x97(sgfVar, n94Var3, a.a);
                    } else {
                        une.b("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                }
            } else if (mx4.class.isAssignableFrom(cls)) {
                lp7 lp7Var = mp7.b;
                sa6 sa6Var = ta6.b;
                sgf sgfVar2 = jy9.c;
                if (qp8.F(a.a()) != 1) {
                    n94Var2 = o94.a;
                }
                w = b97.w(a, lp7Var, sa6Var, sgfVar2, n94Var2, go6.b);
            } else {
                lp7 lp7Var2 = mp7.a;
                sa6 sa6Var2 = ta6.a;
                sgf sgfVar3 = jy9.b;
                if (qp8.F(a.a()) != 1) {
                    n94 n94Var4 = o94.b;
                    if (n94Var4 != null) {
                        n94Var = n94Var4;
                    } else {
                        une.b("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    n94Var = null;
                }
                w = b97.w(a, lp7Var2, sa6Var2, sgfVar3, n94Var, go6.a);
            }
            gy9 gy9Var2 = (gy9) concurrentHashMap.putIfAbsent(cls, w);
            if (gy9Var2 != null) {
                return gy9Var2;
            }
            return w;
        }
        return gy9Var;
    }
}
