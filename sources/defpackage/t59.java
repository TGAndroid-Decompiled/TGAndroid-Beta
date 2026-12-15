package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class t59 {
    public static final t59 c = new t59();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final akd a = new akd((byte) 1);

    public final c3a a(Class cls) {
        boolean z;
        ua4 ua4Var;
        c3a w;
        Class cls2;
        yx5.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        c3a c3aVar = (c3a) concurrentHashMap.get(cls);
        if (c3aVar == null) {
            Class cls3 = f3a.a;
            ua4 ua4Var2 = null;
            if (!zy4.class.isAssignableFrom(cls) && (cls2 = f3a.a) != null && !cls2.isAssignableFrom(cls)) {
                gi6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                return null;
            }
            xb9 a = ((wq6) this.a.a).a(cls);
            if ((a.d & 2) == 2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (zy4.class.isAssignableFrom(cls)) {
                    w = new cd7(f3a.c, va4.a, a.a);
                } else {
                    zjc zjcVar = f3a.b;
                    ua4 ua4Var3 = va4.b;
                    if (ua4Var3 != null) {
                        w = new cd7(zjcVar, ua4Var3, a.a);
                    } else {
                        prb.b("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                }
            } else if (zy4.class.isAssignableFrom(cls)) {
                fs7 fs7Var = gs7.b;
                xd6 xd6Var = yd6.b;
                zjc zjcVar2 = f3a.c;
                if (ct8.F(a.a()) != 1) {
                    ua4Var2 = va4.a;
                }
                w = gc7.w(a, fs7Var, xd6Var, zjcVar2, ua4Var2, br6.b);
            } else {
                fs7 fs7Var2 = gs7.a;
                xd6 xd6Var2 = yd6.a;
                zjc zjcVar3 = f3a.b;
                if (ct8.F(a.a()) != 1) {
                    ua4 ua4Var4 = va4.b;
                    if (ua4Var4 != null) {
                        ua4Var = ua4Var4;
                    } else {
                        prb.b("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    ua4Var = null;
                }
                w = gc7.w(a, fs7Var2, xd6Var2, zjcVar3, ua4Var, br6.a);
            }
            c3a c3aVar2 = (c3a) concurrentHashMap.putIfAbsent(cls, w);
            if (c3aVar2 != null) {
                return c3aVar2;
            }
            return w;
        }
        return c3aVar;
    }
}
