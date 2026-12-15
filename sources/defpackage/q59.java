package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class q59 {
    public static final q59 c = new q59();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final rjd a = new rjd((byte) 1);

    public final z2a a(Class cls) {
        boolean z;
        sa4 sa4Var;
        z2a w;
        Class cls2;
        wx5.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        z2a z2aVar = (z2a) concurrentHashMap.get(cls);
        if (z2aVar == null) {
            Class cls3 = c3a.a;
            sa4 sa4Var2 = null;
            if (!xy4.class.isAssignableFrom(cls) && (cls2 = c3a.a) != null && !cls2.isAssignableFrom(cls)) {
                ei6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                return null;
            }
            ub9 a = ((uq6) this.a.a).a(cls);
            if ((a.d & 2) == 2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (xy4.class.isAssignableFrom(cls)) {
                    w = new zc7(c3a.c, ta4.a, a.a);
                } else {
                    sjc sjcVar = c3a.b;
                    sa4 sa4Var3 = ta4.b;
                    if (sa4Var3 != null) {
                        w = new zc7(sjcVar, sa4Var3, a.a);
                    } else {
                        irb.b("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                }
            } else if (xy4.class.isAssignableFrom(cls)) {
                cs7 cs7Var = ds7.b;
                vd6 vd6Var = wd6.b;
                sjc sjcVar2 = c3a.c;
                if (zs8.F(a.a()) != 1) {
                    sa4Var2 = ta4.a;
                }
                w = cc7.w(a, cs7Var, vd6Var, sjcVar2, sa4Var2, zq6.b);
            } else {
                cs7 cs7Var2 = ds7.a;
                vd6 vd6Var2 = wd6.a;
                sjc sjcVar3 = c3a.b;
                if (zs8.F(a.a()) != 1) {
                    sa4 sa4Var4 = ta4.b;
                    if (sa4Var4 != null) {
                        sa4Var = sa4Var4;
                    } else {
                        irb.b("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    sa4Var = null;
                }
                w = cc7.w(a, cs7Var2, vd6Var2, sjcVar3, sa4Var, zq6.a);
            }
            z2a z2aVar2 = (z2a) concurrentHashMap.putIfAbsent(cls, w);
            if (z2aVar2 != null) {
                return z2aVar2;
            }
            return w;
        }
        return z2aVar;
    }
}
