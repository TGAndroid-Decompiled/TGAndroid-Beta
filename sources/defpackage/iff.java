package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class iff {
    public static final iff c = new iff();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final cq6 a = new cq6((byte) 1);

    public final agf a(Class cls) {
        boolean z;
        agf l;
        Class cls2;
        Charset charset = j7f.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            agf agfVar = (agf) concurrentHashMap.get(cls);
            if (agfVar == null) {
                Class cls3 = igf.a;
                if (!q6f.class.isAssignableFrom(cls) && (cls2 = igf.a) != null && !cls2.isAssignableFrom(cls)) {
                    vi6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                vff zzb = ((ybf) this.a.b).zzb(cls);
                if ((zzb.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (q6f.class.isAssignableFrom(cls)) {
                        l = new bef(igf.d, i4f.a, zzb.a);
                    } else {
                        pif pifVar = igf.b;
                        z3f z3fVar = i4f.b;
                        if (z3fVar != null) {
                            l = new bef(pifVar, z3fVar, zzb.a);
                        } else {
                            cub.b("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else if (q6f.class.isAssignableFrom(cls)) {
                    if ((zzb.d & 1) == 1) {
                        l = udf.l(zzb, sef.b, caf.b, igf.d, i4f.a, xcf.b);
                    } else {
                        l = udf.l(zzb, sef.b, caf.b, igf.d, null, xcf.b);
                    }
                } else if ((zzb.d & 1) == 1) {
                    wef wefVar = sef.a;
                    maf mafVar = caf.a;
                    pif pifVar2 = igf.b;
                    z3f z3fVar2 = i4f.b;
                    if (z3fVar2 != null) {
                        l = udf.l(zzb, wefVar, mafVar, pifVar2, z3fVar2, xcf.a);
                    } else {
                        cub.b("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    l = udf.l(zzb, sef.a, caf.a, igf.c, null, xcf.a);
                }
                agf agfVar2 = (agf) concurrentHashMap.putIfAbsent(cls, l);
                if (agfVar2 != null) {
                    return agfVar2;
                }
                return l;
            }
            return agfVar;
        }
        hed.e("messageType");
        return null;
    }
}
