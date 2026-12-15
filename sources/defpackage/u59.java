package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class u59 {
    public static final u59 c = new u59();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final ckd a = new ckd((byte) 1);

    public final d3a a(Class cls) {
        boolean z;
        va4 va4Var;
        d3a w;
        Class cls2;
        zx5.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        d3a d3aVar = (d3a) concurrentHashMap.get(cls);
        if (d3aVar == null) {
            Class cls3 = g3a.a;
            va4 va4Var2 = null;
            if (!az4.class.isAssignableFrom(cls) && (cls2 = g3a.a) != null && !cls2.isAssignableFrom(cls)) {
                hi6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                return null;
            }
            yb9 a = ((xq6) this.a.a).a(cls);
            if ((a.d & 2) == 2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (az4.class.isAssignableFrom(cls)) {
                    w = new dd7(g3a.c, wa4.a, a.a);
                } else {
                    bkc bkcVar = g3a.b;
                    va4 va4Var3 = wa4.b;
                    if (va4Var3 != null) {
                        w = new dd7(bkcVar, va4Var3, a.a);
                    } else {
                        trb.b("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                }
            } else if (az4.class.isAssignableFrom(cls)) {
                gs7 gs7Var = hs7.b;
                yd6 yd6Var = zd6.b;
                bkc bkcVar2 = g3a.c;
                if (dt8.F(a.a()) != 1) {
                    va4Var2 = wa4.a;
                }
                w = hc7.w(a, gs7Var, yd6Var, bkcVar2, va4Var2, cr6.b);
            } else {
                gs7 gs7Var2 = hs7.a;
                yd6 yd6Var2 = zd6.a;
                bkc bkcVar3 = g3a.b;
                if (dt8.F(a.a()) != 1) {
                    va4 va4Var4 = wa4.b;
                    if (va4Var4 != null) {
                        va4Var = va4Var4;
                    } else {
                        trb.b("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    va4Var = null;
                }
                w = hc7.w(a, gs7Var2, yd6Var2, bkcVar3, va4Var, cr6.a);
            }
            d3a d3aVar2 = (d3a) concurrentHashMap.putIfAbsent(cls, w);
            if (d3aVar2 != null) {
                return d3aVar2;
            }
            return w;
        }
        return d3aVar;
    }
}
