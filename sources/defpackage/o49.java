package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class o49 {
    public static final o49 c = new o49();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final xhd a = new xhd((byte) 1);

    public final t1a a(Class cls) {
        boolean z;
        ea4 ea4Var;
        t1a w;
        Class cls2;
        ax5.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        t1a t1aVar = (t1a) concurrentHashMap.get(cls);
        if (t1aVar == null) {
            Class cls3 = w1a.a;
            ea4 ea4Var2 = null;
            if (!jy4.class.isAssignableFrom(cls) && (cls2 = w1a.a) != null && !cls2.isAssignableFrom(cls)) {
                ih6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                return null;
            }
            ta9 a = ((aq6) this.a.a).a(cls);
            if ((a.d & 2) == 2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (jy4.class.isAssignableFrom(cls)) {
                    w = new ec7(w1a.c, fa4.a, a.a);
                } else {
                    zhc zhcVar = w1a.b;
                    ea4 ea4Var3 = fa4.b;
                    if (ea4Var3 != null) {
                        w = new ec7(zhcVar, ea4Var3, a.a);
                    } else {
                        xpb.d("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                }
            } else if (jy4.class.isAssignableFrom(cls)) {
                gr7 gr7Var = hr7.b;
                zc6 zc6Var = ad6.b;
                zhc zhcVar2 = w1a.c;
                if (zr8.F(a.a()) != 1) {
                    ea4Var2 = fa4.a;
                }
                w = ib7.w(a, gr7Var, zc6Var, zhcVar2, ea4Var2, fq6.b);
            } else {
                gr7 gr7Var2 = hr7.a;
                zc6 zc6Var2 = ad6.a;
                zhc zhcVar3 = w1a.b;
                if (zr8.F(a.a()) != 1) {
                    ea4 ea4Var4 = fa4.b;
                    if (ea4Var4 != null) {
                        ea4Var = ea4Var4;
                    } else {
                        xpb.d("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    ea4Var = null;
                }
                w = ib7.w(a, gr7Var2, zc6Var2, zhcVar3, ea4Var, fq6.a);
            }
            t1a t1aVar2 = (t1a) concurrentHashMap.putIfAbsent(cls, w);
            if (t1aVar2 != null) {
                return t1aVar2;
            }
            return w;
        }
        return t1aVar;
    }
}
