package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class f39 {
    public static final f39 c = new f39();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final ghd a = new ghd((byte) 1);

    public final w0a a(Class cls) {
        boolean z;
        x94 x94Var;
        w0a w;
        Class cls2;
        tv5.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        w0a w0aVar = (w0a) concurrentHashMap.get(cls);
        if (w0aVar == null) {
            Class cls3 = z0a.a;
            x94 x94Var2 = null;
            if (!by4.class.isAssignableFrom(cls) && (cls2 = z0a.a) != null && !cls2.isAssignableFrom(cls)) {
                zf6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                return null;
            }
            o99 a = ((oo6) this.a.a).a(cls);
            if ((a.d & 2) == 2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (by4.class.isAssignableFrom(cls)) {
                    w = new fb7(z0a.c, y94.a, a.a);
                } else {
                    ihc ihcVar = z0a.b;
                    x94 x94Var3 = y94.b;
                    if (x94Var3 != null) {
                        w = new fb7(ihcVar, x94Var3, a.a);
                    } else {
                        xob.c("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                }
            } else if (by4.class.isAssignableFrom(cls)) {
                fq7 fq7Var = gq7.b;
                qb6 qb6Var = rb6.b;
                ihc ihcVar2 = z0a.c;
                if (xq8.F(a.a()) != 1) {
                    x94Var2 = y94.a;
                }
                w = ja7.w(a, fq7Var, qb6Var, ihcVar2, x94Var2, to6.b);
            } else {
                fq7 fq7Var2 = gq7.a;
                qb6 qb6Var2 = rb6.a;
                ihc ihcVar3 = z0a.b;
                if (xq8.F(a.a()) != 1) {
                    x94 x94Var4 = y94.b;
                    if (x94Var4 != null) {
                        x94Var = x94Var4;
                    } else {
                        xob.c("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    x94Var = null;
                }
                w = ja7.w(a, fq7Var2, qb6Var2, ihcVar3, x94Var, to6.a);
            }
            w0a w0aVar2 = (w0a) concurrentHashMap.putIfAbsent(cls, w);
            if (w0aVar2 != null) {
                return w0aVar2;
            }
            return w;
        }
        return w0aVar;
    }
}
