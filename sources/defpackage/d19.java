package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class d19 {
    public static final d19 c = new d19();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final oed a = new oed((byte) 1);

    public final vy9 a(Class cls) {
        boolean z;
        c94 c94Var;
        vy9 w;
        Class cls2;
        pu5.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        vy9 vy9Var = (vy9) concurrentHashMap.get(cls);
        if (vy9Var == null) {
            Class cls3 = yy9.a;
            c94 c94Var2 = null;
            if (!xw4.class.isAssignableFrom(cls) && (cls2 = yy9.a) != null && !cls2.isAssignableFrom(cls)) {
                te6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                return null;
            }
            i79 a = ((jn6) this.a.a).a(cls);
            if ((a.d & 2) == 2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (xw4.class.isAssignableFrom(cls)) {
                    w = new aa7(yy9.c, d94.a, a.a);
                } else {
                    tec tecVar = yy9.b;
                    c94 c94Var3 = d94.b;
                    if (c94Var3 != null) {
                        w = new aa7(tecVar, c94Var3, a.a);
                    } else {
                        nmb.g("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                }
            } else if (xw4.class.isAssignableFrom(cls)) {
                ep7 ep7Var = fp7.b;
                la6 la6Var = ma6.b;
                tec tecVar2 = yy9.c;
                if (vo8.F(a.a()) != 1) {
                    c94Var2 = d94.a;
                }
                w = e97.w(a, ep7Var, la6Var, tecVar2, c94Var2, on6.b);
            } else {
                ep7 ep7Var2 = fp7.a;
                la6 la6Var2 = ma6.a;
                tec tecVar3 = yy9.b;
                if (vo8.F(a.a()) != 1) {
                    c94 c94Var4 = d94.b;
                    if (c94Var4 != null) {
                        c94Var = c94Var4;
                    } else {
                        nmb.g("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    c94Var = null;
                }
                w = e97.w(a, ep7Var2, la6Var2, tecVar3, c94Var, on6.a);
            }
            vy9 vy9Var2 = (vy9) concurrentHashMap.putIfAbsent(cls, w);
            if (vy9Var2 != null) {
                return vy9Var2;
            }
            return w;
        }
        return vy9Var;
    }
}
