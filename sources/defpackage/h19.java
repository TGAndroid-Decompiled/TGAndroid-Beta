package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class h19 {
    public static final h19 c = new h19();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final sed a = new sed((byte) 1);

    public final zy9 a(Class cls) {
        boolean z;
        c94 c94Var;
        zy9 w;
        Class cls2;
        pu5.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        zy9 zy9Var = (zy9) concurrentHashMap.get(cls);
        if (zy9Var == null) {
            Class cls3 = cz9.a;
            c94 c94Var2 = null;
            if (!xw4.class.isAssignableFrom(cls) && (cls2 = cz9.a) != null && !cls2.isAssignableFrom(cls)) {
                te6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                return null;
            }
            n79 a = ((jn6) this.a.a).a(cls);
            if ((a.d & 2) == 2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (xw4.class.isAssignableFrom(cls)) {
                    w = new aa7(cz9.c, d94.a, a.a);
                } else {
                    yec yecVar = cz9.b;
                    c94 c94Var3 = d94.b;
                    if (c94Var3 != null) {
                        w = new aa7(yecVar, c94Var3, a.a);
                    } else {
                        rmb.g("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                }
            } else if (xw4.class.isAssignableFrom(cls)) {
                fp7 fp7Var = gp7.b;
                la6 la6Var = ma6.b;
                yec yecVar2 = cz9.c;
                if (zo8.F(a.a()) != 1) {
                    c94Var2 = d94.a;
                }
                w = e97.w(a, fp7Var, la6Var, yecVar2, c94Var2, on6.b);
            } else {
                fp7 fp7Var2 = gp7.a;
                la6 la6Var2 = ma6.a;
                yec yecVar3 = cz9.b;
                if (zo8.F(a.a()) != 1) {
                    c94 c94Var4 = d94.b;
                    if (c94Var4 != null) {
                        c94Var = c94Var4;
                    } else {
                        rmb.g("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    c94Var = null;
                }
                w = e97.w(a, fp7Var2, la6Var2, yecVar3, c94Var, on6.a);
            }
            zy9 zy9Var2 = (zy9) concurrentHashMap.putIfAbsent(cls, w);
            if (zy9Var2 != null) {
                return zy9Var2;
            }
            return w;
        }
        return zy9Var;
    }
}
