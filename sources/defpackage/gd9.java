package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class gd9 {
    public static final gd9 c = new gd9();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final wvd a = new wvd((byte) 1);

    public final jba a(Class cls) {
        boolean z;
        hf4 hf4Var;
        jba w;
        Class cls2;
        i46.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        jba jbaVar = (jba) concurrentHashMap.get(cls);
        if (jbaVar == null) {
            Class cls3 = mba.a;
            hf4 hf4Var2 = null;
            if (!f45.class.isAssignableFrom(cls) && (cls2 = mba.a) != null && !cls2.isAssignableFrom(cls)) {
                to6.k("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                return null;
            }
            qj9 a = ((ox6) this.a.b).a(cls);
            if ((a.d & 2) == 2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (f45.class.isAssignableFrom(cls)) {
                    w = new rj7(mba.c, if4.a, a.a);
                } else {
                    stc stcVar = mba.b;
                    hf4 hf4Var3 = if4.b;
                    if (hf4Var3 != null) {
                        w = new rj7(stcVar, hf4Var3, a.a);
                    } else {
                        qac.g("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                }
            } else if (f45.class.isAssignableFrom(cls)) {
                iz7 iz7Var = jz7.b;
                lk6 lk6Var = mk6.b;
                stc stcVar2 = mba.c;
                if (k09.F(a.a()) != 1) {
                    hf4Var2 = if4.a;
                }
                w = vi7.w(a, iz7Var, lk6Var, stcVar2, hf4Var2, tx6.b);
            } else {
                iz7 iz7Var2 = jz7.a;
                lk6 lk6Var2 = mk6.a;
                stc stcVar3 = mba.b;
                if (k09.F(a.a()) != 1) {
                    hf4 hf4Var4 = if4.b;
                    if (hf4Var4 != null) {
                        hf4Var = hf4Var4;
                    } else {
                        qac.g("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    hf4Var = null;
                }
                w = vi7.w(a, iz7Var2, lk6Var2, stcVar3, hf4Var, tx6.a);
            }
            jba jbaVar2 = (jba) concurrentHashMap.putIfAbsent(cls, w);
            if (jbaVar2 != null) {
                return jbaVar2;
            }
            return w;
        }
        return jbaVar;
    }
}
