package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class f59 {
    public static final f59 c = new f59();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final u6g a = new u6g((byte) 1);

    public final j2a a(Class cls) {
        boolean z;
        nb4 nb4Var;
        j2a w;
        Class cls2;
        py5.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        j2a j2aVar = (j2a) concurrentHashMap.get(cls);
        if (j2aVar == null) {
            Class cls3 = m2a.a;
            nb4 nb4Var2 = null;
            if (!b05.class.isAssignableFrom(cls) && (cls2 = m2a.a) != null && !cls2.isAssignableFrom(cls)) {
                ji6.l("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                return null;
            }
            kb9 a = ((yq6) this.a.a).a(cls);
            if ((a.d & 2) == 2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (b05.class.isAssignableFrom(cls)) {
                    w = new wc7(m2a.c, ob4.a, a.a);
                } else {
                    w4f w4fVar = m2a.b;
                    nb4 nb4Var3 = ob4.b;
                    if (nb4Var3 != null) {
                        w = new wc7(w4fVar, nb4Var3, a.a);
                    } else {
                        vce.b("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                }
            } else if (b05.class.isAssignableFrom(cls)) {
                ms7 ms7Var = ns7.b;
                ce6 ce6Var = de6.b;
                w4f w4fVar2 = m2a.c;
                if (vs8.F(a.a()) != 1) {
                    nb4Var2 = ob4.a;
                }
                w = zb7.w(a, ms7Var, ce6Var, w4fVar2, nb4Var2, dr6.b);
            } else {
                ms7 ms7Var2 = ns7.a;
                ce6 ce6Var2 = de6.a;
                w4f w4fVar3 = m2a.b;
                if (vs8.F(a.a()) != 1) {
                    nb4 nb4Var4 = ob4.b;
                    if (nb4Var4 != null) {
                        nb4Var = nb4Var4;
                    } else {
                        vce.b("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    nb4Var = null;
                }
                w = zb7.w(a, ms7Var2, ce6Var2, w4fVar3, nb4Var, dr6.a);
            }
            j2a j2aVar2 = (j2a) concurrentHashMap.putIfAbsent(cls, w);
            if (j2aVar2 != null) {
                return j2aVar2;
            }
            return w;
        }
        return j2aVar;
    }
}
