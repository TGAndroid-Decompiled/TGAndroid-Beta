package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class ge9 {
    public static final ge9 c = new ge9();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final fxd a = new fxd((byte) 1);

    public final jca a(Class cls) {
        boolean z;
        jf4 jf4Var;
        jca w;
        Class cls2;
        l46.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        jca jcaVar = (jca) concurrentHashMap.get(cls);
        if (jcaVar == null) {
            Class cls3 = mca.a;
            jf4 jf4Var2 = null;
            if (!h45.class.isAssignableFrom(cls) && (cls2 = mca.a) != null && !cls2.isAssignableFrom(cls)) {
                wo6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                return null;
            }
            rk9 a = ((rx6) this.a.b).a(cls);
            if ((a.d & 2) == 2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (h45.class.isAssignableFrom(cls)) {
                    w = new gk7(mca.c, kf4.a, a.a);
                } else {
                    bvc bvcVar = mca.b;
                    jf4 jf4Var3 = kf4.b;
                    if (jf4Var3 != null) {
                        w = new gk7(bvcVar, jf4Var3, a.a);
                    } else {
                        w5c.h("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                }
            } else if (h45.class.isAssignableFrom(cls)) {
                wz7 wz7Var = xz7.b;
                nk6 nk6Var = ok6.b;
                bvc bvcVar2 = mca.c;
                if (j19.F(a.a()) != 1) {
                    jf4Var2 = kf4.a;
                }
                w = jj7.w(a, wz7Var, nk6Var, bvcVar2, jf4Var2, xx6.b);
            } else {
                wz7 wz7Var2 = xz7.a;
                nk6 nk6Var2 = ok6.a;
                bvc bvcVar3 = mca.b;
                if (j19.F(a.a()) != 1) {
                    jf4 jf4Var4 = kf4.b;
                    if (jf4Var4 != null) {
                        jf4Var = jf4Var4;
                    } else {
                        w5c.h("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    jf4Var = null;
                }
                w = jj7.w(a, wz7Var2, nk6Var2, bvcVar3, jf4Var, xx6.a);
            }
            jca jcaVar2 = (jca) concurrentHashMap.putIfAbsent(cls, w);
            if (jcaVar2 != null) {
                return jcaVar2;
            }
            return w;
        }
        return jcaVar;
    }
}
