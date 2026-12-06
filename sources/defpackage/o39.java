package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class o39 {
    public static final o39 c = new o39();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final mhd a = new mhd((byte) 1);

    public final h1a a(Class cls) {
        boolean z;
        ba4 ba4Var;
        h1a w;
        Class cls2;
        yv5.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        h1a h1aVar = (h1a) concurrentHashMap.get(cls);
        if (h1aVar == null) {
            Class cls3 = k1a.a;
            ba4 ba4Var2 = null;
            if (!hy4.class.isAssignableFrom(cls) && (cls2 = k1a.a) != null && !cls2.isAssignableFrom(cls)) {
                eg6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                return null;
            }
            x99 a = ((uo6) this.a.a).a(cls);
            if ((a.d & 2) == 2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (hy4.class.isAssignableFrom(cls)) {
                    w = new lb7(k1a.c, ca4.a, a.a);
                } else {
                    phc phcVar = k1a.b;
                    ba4 ba4Var3 = ca4.b;
                    if (ba4Var3 != null) {
                        w = new lb7(phcVar, ba4Var3, a.a);
                    } else {
                        fpb.c("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                }
            } else if (hy4.class.isAssignableFrom(cls)) {
                lq7 lq7Var = mq7.b;
                vb6 vb6Var = wb6.b;
                phc phcVar2 = k1a.c;
                if (er8.F(a.a()) != 1) {
                    ba4Var2 = ca4.a;
                }
                w = pa7.w(a, lq7Var, vb6Var, phcVar2, ba4Var2, zo6.b);
            } else {
                lq7 lq7Var2 = mq7.a;
                vb6 vb6Var2 = wb6.a;
                phc phcVar3 = k1a.b;
                if (er8.F(a.a()) != 1) {
                    ba4 ba4Var4 = ca4.b;
                    if (ba4Var4 != null) {
                        ba4Var = ba4Var4;
                    } else {
                        fpb.c("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    ba4Var = null;
                }
                w = pa7.w(a, lq7Var2, vb6Var2, phcVar3, ba4Var, zo6.a);
            }
            h1a h1aVar2 = (h1a) concurrentHashMap.putIfAbsent(cls, w);
            if (h1aVar2 != null) {
                return h1aVar2;
            }
            return w;
        }
        return h1aVar;
    }
}
