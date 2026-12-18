package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class oc9 {
    public static final oc9 c = new oc9();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final sud a = new sud((byte) 1);

    public final vaa a(Class cls) {
        boolean z;
        fe4 fe4Var;
        vaa w;
        Class cls2;
        e36.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        vaa vaaVar = (vaa) concurrentHashMap.get(cls);
        if (vaaVar == null) {
            Class cls3 = yaa.a;
            fe4 fe4Var2 = null;
            if (!d35.class.isAssignableFrom(cls) && (cls2 = yaa.a) != null && !cls2.isAssignableFrom(cls)) {
                nn6.k("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                return null;
            }
            wi9 a = ((gw6) this.a.b).a(cls);
            if ((a.d & 2) == 2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (d35.class.isAssignableFrom(cls)) {
                    w = new vi7(yaa.c, ge4.a, a.a);
                } else {
                    tsc tscVar = yaa.b;
                    fe4 fe4Var3 = ge4.b;
                    if (fe4Var3 != null) {
                        w = new vi7(tscVar, fe4Var3, a.a);
                    } else {
                        wzb.b("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                }
            } else if (d35.class.isAssignableFrom(cls)) {
                ky7 ky7Var = ly7.b;
                ej6 ej6Var = fj6.b;
                tsc tscVar2 = yaa.c;
                if (wz8.F(a.a()) != 1) {
                    fe4Var2 = ge4.a;
                }
                w = yh7.w(a, ky7Var, ej6Var, tscVar2, fe4Var2, mw6.b);
            } else {
                ky7 ky7Var2 = ly7.a;
                ej6 ej6Var2 = fj6.a;
                tsc tscVar3 = yaa.b;
                if (wz8.F(a.a()) != 1) {
                    fe4 fe4Var4 = ge4.b;
                    if (fe4Var4 != null) {
                        fe4Var = fe4Var4;
                    } else {
                        wzb.b("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    fe4Var = null;
                }
                w = yh7.w(a, ky7Var2, ej6Var2, tscVar3, fe4Var, mw6.a);
            }
            vaa vaaVar2 = (vaa) concurrentHashMap.putIfAbsent(cls, w);
            if (vaaVar2 != null) {
                return vaaVar2;
            }
            return w;
        }
        return vaaVar;
    }
}
