package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class luf {
    public static final luf c = new luf();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final fid a = new fid((byte) 2);

    public final ouf a(Class cls) {
        boolean z;
        ouf j;
        Class cls2;
        Charset charset = zsf.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            ouf oufVar = (ouf) concurrentHashMap.get(cls);
            if (oufVar == null) {
                Class cls3 = puf.a;
                if (!qsf.class.isAssignableFrom(cls) && (cls2 = puf.a) != null && !cls2.isAssignableFrom(cls)) {
                    jh6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                nuf zzb = ((vtf) this.a.b).zzb(cls);
                if ((zzb.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (qsf.class.isAssignableFrom(cls)) {
                        j = new huf(puf.c, ksf.a, zzb.a);
                    } else {
                        yuf yufVar = puf.b;
                        jsf jsfVar = ksf.b;
                        if (jsfVar != null) {
                            j = new huf(yufVar, jsfVar, zzb.a);
                        } else {
                            bqb.d("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else if (qsf.class.isAssignableFrom(cls)) {
                    if (zzb.a() - 1 != 1) {
                        int i = juf.a;
                        rtf rtfVar = ttf.b;
                        yuf yufVar2 = puf.c;
                        jsf jsfVar2 = ksf.a;
                        int i2 = xtf.a;
                        j = guf.j(zzb, rtfVar, yufVar2, jsfVar2);
                    } else {
                        int i3 = juf.a;
                        rtf rtfVar2 = ttf.b;
                        yuf yufVar3 = puf.c;
                        int i4 = xtf.a;
                        j = guf.j(zzb, rtfVar2, yufVar3, null);
                    }
                } else if (zzb.a() - 1 != 1) {
                    int i5 = juf.a;
                    ptf ptfVar = ttf.a;
                    yuf yufVar4 = puf.b;
                    jsf jsfVar3 = ksf.b;
                    if (jsfVar3 != null) {
                        int i6 = xtf.a;
                        j = guf.j(zzb, ptfVar, yufVar4, jsfVar3);
                    } else {
                        bqb.d("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    int i7 = juf.a;
                    ptf ptfVar2 = ttf.a;
                    yuf yufVar5 = puf.b;
                    int i8 = xtf.a;
                    j = guf.j(zzb, ptfVar2, yufVar5, null);
                }
                ouf oufVar2 = (ouf) concurrentHashMap.putIfAbsent(cls, j);
                if (oufVar2 == null) {
                    return j;
                }
                return oufVar2;
            }
            return oufVar;
        }
        c9d.i("messageType");
        return null;
    }
}
