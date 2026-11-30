package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class d09 {
    public static final d09 c = new d09();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final pdd a = new pdd((byte) 1);

    public final wx9 a(Class cls) {
        boolean z;
        h84 h84Var;
        wx9 w;
        Class cls2;
        st5.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        wx9 wx9Var = (wx9) concurrentHashMap.get(cls);
        if (wx9Var == null) {
            Class cls3 = zx9.a;
            h84 h84Var2 = null;
            if (!bw4.class.isAssignableFrom(cls) && (cls2 = zx9.a) != null && !cls2.isAssignableFrom(cls)) {
                wd6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                return null;
            }
            j69 a = ((mm6) this.a.b).a(cls);
            if ((a.d & 2) == 2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (bw4.class.isAssignableFrom(cls)) {
                    w = new a97(zx9.c, i84.a, a.a);
                } else {
                    rdc rdcVar = zx9.b;
                    h84 h84Var3 = i84.b;
                    if (h84Var3 != null) {
                        w = new a97(rdcVar, h84Var3, a.a);
                    } else {
                        llb.g("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                }
            } else if (bw4.class.isAssignableFrom(cls)) {
                fo7 fo7Var = go7.b;
                n96 n96Var = o96.b;
                rdc rdcVar2 = zx9.c;
                if (tn8.F(a.a()) != 1) {
                    h84Var2 = i84.a;
                }
                w = e87.w(a, fo7Var, n96Var, rdcVar2, h84Var2, rm6.b);
            } else {
                fo7 fo7Var2 = go7.a;
                n96 n96Var2 = o96.a;
                rdc rdcVar3 = zx9.b;
                if (tn8.F(a.a()) != 1) {
                    h84 h84Var4 = i84.b;
                    if (h84Var4 != null) {
                        h84Var = h84Var4;
                    } else {
                        llb.g("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    h84Var = null;
                }
                w = e87.w(a, fo7Var2, n96Var2, rdcVar3, h84Var, rm6.a);
            }
            wx9 wx9Var2 = (wx9) concurrentHashMap.putIfAbsent(cls, w);
            if (wx9Var2 != null) {
                return wx9Var2;
            }
            return w;
        }
        return wx9Var;
    }
}
