package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class vpf {
    public static final vpf c = new vpf();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final pdd a = new pdd((byte) 2);

    public final ypf a(Class cls) {
        boolean z;
        ypf j;
        Class cls2;
        Charset charset = jof.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            ypf ypfVar = (ypf) concurrentHashMap.get(cls);
            if (ypfVar == null) {
                Class cls3 = zpf.a;
                if (!aof.class.isAssignableFrom(cls) && (cls2 = zpf.a) != null && !cls2.isAssignableFrom(cls)) {
                    wd6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                xpf zzb = ((fpf) this.a.b).zzb(cls);
                if ((zzb.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (aof.class.isAssignableFrom(cls)) {
                        j = new rpf(zpf.c, unf.a, zzb.a);
                    } else {
                        iqf iqfVar = zpf.b;
                        tnf tnfVar = unf.b;
                        if (tnfVar != null) {
                            j = new rpf(iqfVar, tnfVar, zzb.a);
                        } else {
                            llb.g("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else if (aof.class.isAssignableFrom(cls)) {
                    if (zzb.a() - 1 != 1) {
                        int i = tpf.a;
                        bpf bpfVar = dpf.b;
                        iqf iqfVar2 = zpf.c;
                        tnf tnfVar2 = unf.a;
                        int i2 = hpf.a;
                        j = qpf.j(zzb, bpfVar, iqfVar2, tnfVar2);
                    } else {
                        int i3 = tpf.a;
                        bpf bpfVar2 = dpf.b;
                        iqf iqfVar3 = zpf.c;
                        int i4 = hpf.a;
                        j = qpf.j(zzb, bpfVar2, iqfVar3, null);
                    }
                } else if (zzb.a() - 1 != 1) {
                    int i5 = tpf.a;
                    zof zofVar = dpf.a;
                    iqf iqfVar4 = zpf.b;
                    tnf tnfVar3 = unf.b;
                    if (tnfVar3 != null) {
                        int i6 = hpf.a;
                        j = qpf.j(zzb, zofVar, iqfVar4, tnfVar3);
                    } else {
                        llb.g("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    int i7 = tpf.a;
                    zof zofVar2 = dpf.a;
                    iqf iqfVar5 = zpf.b;
                    int i8 = hpf.a;
                    j = qpf.j(zzb, zofVar2, iqfVar5, null);
                }
                ypf ypfVar2 = (ypf) concurrentHashMap.putIfAbsent(cls, j);
                if (ypfVar2 == null) {
                    return j;
                }
                return ypfVar2;
            }
            return ypfVar;
        }
        p4d.j("messageType");
        return null;
    }
}
