package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class g19 {
    public static final g19 c = new g19();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final red a = new red((byte) 1);

    public final yy9 a(Class cls) {
        boolean z;
        d94 d94Var;
        yy9 w;
        Class cls2;
        qu5.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        yy9 yy9Var = (yy9) concurrentHashMap.get(cls);
        if (yy9Var == null) {
            Class cls3 = bz9.a;
            d94 d94Var2 = null;
            if (!yw4.class.isAssignableFrom(cls) && (cls2 = bz9.a) != null && !cls2.isAssignableFrom(cls)) {
                ue6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                return null;
            }
            l79 a = ((kn6) this.a.a).a(cls);
            if ((a.d & 2) == 2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (yw4.class.isAssignableFrom(cls)) {
                    w = new ba7(bz9.c, e94.a, a.a);
                } else {
                    wec wecVar = bz9.b;
                    d94 d94Var3 = e94.b;
                    if (d94Var3 != null) {
                        w = new ba7(wecVar, d94Var3, a.a);
                    } else {
                        qmb.g("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                }
            } else if (yw4.class.isAssignableFrom(cls)) {
                fp7 fp7Var = gp7.b;
                la6 la6Var = ma6.b;
                wec wecVar2 = bz9.c;
                if (yo8.F(a.a()) != 1) {
                    d94Var2 = e94.a;
                }
                w = f97.w(a, fp7Var, la6Var, wecVar2, d94Var2, pn6.b);
            } else {
                fp7 fp7Var2 = gp7.a;
                la6 la6Var2 = ma6.a;
                wec wecVar3 = bz9.b;
                if (yo8.F(a.a()) != 1) {
                    d94 d94Var4 = e94.b;
                    if (d94Var4 != null) {
                        d94Var = d94Var4;
                    } else {
                        qmb.g("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    d94Var = null;
                }
                w = f97.w(a, fp7Var2, la6Var2, wecVar3, d94Var, pn6.a);
            }
            yy9 yy9Var2 = (yy9) concurrentHashMap.putIfAbsent(cls, w);
            if (yy9Var2 != null) {
                return yy9Var2;
            }
            return w;
        }
        return yy9Var;
    }
}
