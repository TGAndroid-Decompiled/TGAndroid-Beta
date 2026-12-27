package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class ce9 {
    public static final ce9 c = new ce9();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final mgf a = new mgf((byte) 1);

    public final bca a(Class cls) {
        boolean z;
        cf4 cf4Var;
        bca w;
        Class cls2;
        d46.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        bca bcaVar = (bca) concurrentHashMap.get(cls);
        if (bcaVar == null) {
            Class cls3 = eca.a;
            cf4 cf4Var2 = null;
            if (!c45.class.isAssignableFrom(cls) && (cls2 = eca.a) != null && !cls2.isAssignableFrom(cls)) {
                po6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                return null;
            }
            lk9 a = ((kx6) this.a.b).a(cls);
            if ((a.d & 2) == 2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (c45.class.isAssignableFrom(cls)) {
                    w = new wj7(eca.c, df4.a, a.a);
                } else {
                    fee feeVar = eca.b;
                    cf4 cf4Var3 = df4.b;
                    if (cf4Var3 != null) {
                        w = new wj7(feeVar, cf4Var3, a.a);
                    } else {
                        dld.b("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                }
            } else if (c45.class.isAssignableFrom(cls)) {
                sz7 sz7Var = tz7.b;
                hk6 hk6Var = ik6.b;
                fee feeVar2 = eca.c;
                if (g19.F(a.a()) != 1) {
                    cf4Var2 = df4.a;
                }
                w = aj7.w(a, sz7Var, hk6Var, feeVar2, cf4Var2, qx6.b);
            } else {
                sz7 sz7Var2 = tz7.a;
                hk6 hk6Var2 = ik6.a;
                fee feeVar3 = eca.b;
                if (g19.F(a.a()) != 1) {
                    cf4 cf4Var4 = df4.b;
                    if (cf4Var4 != null) {
                        cf4Var = cf4Var4;
                    } else {
                        dld.b("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    cf4Var = null;
                }
                w = aj7.w(a, sz7Var2, hk6Var2, feeVar3, cf4Var, qx6.a);
            }
            bca bcaVar2 = (bca) concurrentHashMap.putIfAbsent(cls, w);
            if (bcaVar2 != null) {
                return bcaVar2;
            }
            return w;
        }
        return bcaVar;
    }
}
