package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class dz8 {
    public static final dz8 c = new dz8();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final jcd a = new jcd((byte) 1);

    public final yw9 a(Class cls) {
        boolean z;
        z84 z84Var;
        yw9 w;
        Class cls2;
        kt5.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        yw9 yw9Var = (yw9) concurrentHashMap.get(cls);
        if (yw9Var == null) {
            Class cls3 = bx9.a;
            z84 z84Var2 = null;
            if (!bw4.class.isAssignableFrom(cls) && (cls2 = bx9.a) != null && !cls2.isAssignableFrom(cls)) {
                no5.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                return null;
            }
            k59 a = ((dm6) this.a.b).a(cls);
            if ((a.d & 2) == 2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (bw4.class.isAssignableFrom(cls)) {
                    w = new s87(bx9.c, a94.a, a.a);
                } else {
                    vcc vccVar = bx9.b;
                    z84 z84Var3 = a94.b;
                    if (z84Var3 != null) {
                        w = new s87(vccVar, z84Var3, a.a);
                    } else {
                        okb.g("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                }
            } else if (bw4.class.isAssignableFrom(cls)) {
                yn7 yn7Var = zn7.b;
                f96 f96Var = g96.b;
                vcc vccVar2 = bx9.c;
                if (um8.F(a.a()) != 1) {
                    z84Var2 = a94.a;
                }
                w = w77.w(a, yn7Var, f96Var, vccVar2, z84Var2, im6.b);
            } else {
                yn7 yn7Var2 = zn7.a;
                f96 f96Var2 = g96.a;
                vcc vccVar3 = bx9.b;
                if (um8.F(a.a()) != 1) {
                    z84 z84Var4 = a94.b;
                    if (z84Var4 != null) {
                        z84Var = z84Var4;
                    } else {
                        okb.g("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    z84Var = null;
                }
                w = w77.w(a, yn7Var2, f96Var2, vccVar3, z84Var, im6.a);
            }
            yw9 yw9Var2 = (yw9) concurrentHashMap.putIfAbsent(cls, w);
            if (yw9Var2 != null) {
                return yw9Var2;
            }
            return w;
        }
        return yw9Var;
    }
}
