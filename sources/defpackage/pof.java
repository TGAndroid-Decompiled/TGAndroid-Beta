package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class pof {
    public static final pof c = new pof();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final jcd a = new jcd((byte) 2);

    public final sof a(Class cls) {
        boolean z;
        sof j;
        Class cls2;
        Charset charset = dnf.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            sof sofVar = (sof) concurrentHashMap.get(cls);
            if (sofVar == null) {
                Class cls3 = tof.a;
                if (!umf.class.isAssignableFrom(cls) && (cls2 = tof.a) != null && !cls2.isAssignableFrom(cls)) {
                    no5.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                rof zzb = ((znf) this.a.b).zzb(cls);
                if ((zzb.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (umf.class.isAssignableFrom(cls)) {
                        j = new lof(tof.c, omf.a, zzb.a);
                    } else {
                        cpf cpfVar = tof.b;
                        nmf nmfVar = omf.b;
                        if (nmfVar != null) {
                            j = new lof(cpfVar, nmfVar, zzb.a);
                        } else {
                            okb.g("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else if (umf.class.isAssignableFrom(cls)) {
                    if (zzb.a() - 1 != 1) {
                        int i = nof.a;
                        vnf vnfVar = xnf.b;
                        cpf cpfVar2 = tof.c;
                        nmf nmfVar2 = omf.a;
                        int i2 = bof.a;
                        j = kof.j(zzb, vnfVar, cpfVar2, nmfVar2);
                    } else {
                        int i3 = nof.a;
                        vnf vnfVar2 = xnf.b;
                        cpf cpfVar3 = tof.c;
                        int i4 = bof.a;
                        j = kof.j(zzb, vnfVar2, cpfVar3, null);
                    }
                } else if (zzb.a() - 1 != 1) {
                    int i5 = nof.a;
                    tnf tnfVar = xnf.a;
                    cpf cpfVar4 = tof.b;
                    nmf nmfVar3 = omf.b;
                    if (nmfVar3 != null) {
                        int i6 = bof.a;
                        j = kof.j(zzb, tnfVar, cpfVar4, nmfVar3);
                    } else {
                        okb.g("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    int i7 = nof.a;
                    tnf tnfVar2 = xnf.a;
                    cpf cpfVar5 = tof.b;
                    int i8 = bof.a;
                    j = kof.j(zzb, tnfVar2, cpfVar5, null);
                }
                sof sofVar2 = (sof) concurrentHashMap.putIfAbsent(cls, j);
                if (sofVar2 == null) {
                    return j;
                }
                return sofVar2;
            }
            return sofVar;
        }
        w3d.j("messageType");
        return null;
    }
}
