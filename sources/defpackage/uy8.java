package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class uy8 {
    public static final uy8 c = new uy8();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final wbd a = new wbd((byte) 1);

    public final ow9 a(Class cls) {
        boolean z;
        f84 f84Var;
        ow9 w;
        Class cls2;
        ps5.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        ow9 ow9Var = (ow9) concurrentHashMap.get(cls);
        if (ow9Var == null) {
            Class cls3 = rw9.a;
            f84 f84Var2 = null;
            if (!gv4.class.isAssignableFrom(cls) && (cls2 = rw9.a) != null && !cls2.isAssignableFrom(cls)) {
                kr5.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                return null;
            }
            d59 a = ((il6) this.a.b).a(cls);
            if ((a.d & 2) == 2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (gv4.class.isAssignableFrom(cls)) {
                    w = new y77(rw9.c, g84.a, a.a);
                } else {
                    kcc kccVar = rw9.b;
                    f84 f84Var3 = g84.b;
                    if (f84Var3 != null) {
                        w = new y77(kccVar, f84Var3, a.a);
                    } else {
                        wtb.i("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                }
            } else if (gv4.class.isAssignableFrom(cls)) {
                dn7 dn7Var = en7.b;
                k86 k86Var = l86.b;
                kcc kccVar2 = rw9.c;
                if (km8.F(a.a()) != 1) {
                    f84Var2 = g84.a;
                }
                w = c77.w(a, dn7Var, k86Var, kccVar2, f84Var2, nl6.b);
            } else {
                dn7 dn7Var2 = en7.a;
                k86 k86Var2 = l86.a;
                kcc kccVar3 = rw9.b;
                if (km8.F(a.a()) != 1) {
                    f84 f84Var4 = g84.b;
                    if (f84Var4 != null) {
                        f84Var = f84Var4;
                    } else {
                        wtb.i("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    f84Var = null;
                }
                w = c77.w(a, dn7Var2, k86Var2, kccVar3, f84Var, nl6.a);
            }
            ow9 ow9Var2 = (ow9) concurrentHashMap.putIfAbsent(cls, w);
            if (ow9Var2 != null) {
                return ow9Var2;
            }
            return w;
        }
        return ow9Var;
    }
}
