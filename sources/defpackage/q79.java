package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class q79 {
    public static final q79 c = new q79();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final mnd a = new mnd((byte) 1);

    public final z4a a(Class cls) {
        boolean z;
        sa4 sa4Var;
        z4a w;
        Class cls2;
        my5.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        z4a z4aVar = (z4a) concurrentHashMap.get(cls);
        if (z4aVar == null) {
            Class cls3 = c5a.a;
            sa4 sa4Var2 = null;
            if (!gz4.class.isAssignableFrom(cls) && (cls2 = c5a.a) != null && !cls2.isAssignableFrom(cls)) {
                vi6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                return null;
            }
            wd9 a = ((pr6) this.a.b).a(cls);
            if ((a.d & 2) == 2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (gz4.class.isAssignableFrom(cls)) {
                    w = new ge7(c5a.c, ta4.a, a.a);
                } else {
                    smc smcVar = c5a.b;
                    sa4 sa4Var3 = ta4.b;
                    if (sa4Var3 != null) {
                        w = new ge7(smcVar, sa4Var3, a.a);
                    } else {
                        cub.b("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                }
            } else if (gz4.class.isAssignableFrom(cls)) {
                kt7 kt7Var = lt7.b;
                me6 me6Var = ne6.b;
                smc smcVar2 = c5a.c;
                if (vu8.F(a.a()) != 1) {
                    sa4Var2 = ta4.a;
                }
                w = kd7.w(a, kt7Var, me6Var, smcVar2, sa4Var2, vr6.b);
            } else {
                kt7 kt7Var2 = lt7.a;
                me6 me6Var2 = ne6.a;
                smc smcVar3 = c5a.b;
                if (vu8.F(a.a()) != 1) {
                    sa4 sa4Var4 = ta4.b;
                    if (sa4Var4 != null) {
                        sa4Var = sa4Var4;
                    } else {
                        cub.b("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    sa4Var = null;
                }
                w = kd7.w(a, kt7Var2, me6Var2, smcVar3, sa4Var, vr6.a);
            }
            z4a z4aVar2 = (z4a) concurrentHashMap.putIfAbsent(cls, w);
            if (z4aVar2 != null) {
                return z4aVar2;
            }
            return w;
        }
        return z4aVar;
    }
}
