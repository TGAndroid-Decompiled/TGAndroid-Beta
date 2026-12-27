package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class jsh {
    public static final jsh c = new jsh();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final mgf a = new mgf((byte) 2);

    public final msh a(Class cls) {
        boolean z;
        msh j;
        Class cls2;
        Charset charset = xqh.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            msh mshVar = (msh) concurrentHashMap.get(cls);
            if (mshVar == null) {
                Class cls3 = nsh.a;
                if (!oqh.class.isAssignableFrom(cls) && (cls2 = nsh.a) != null && !cls2.isAssignableFrom(cls)) {
                    po6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                lsh zzb = ((trh) this.a.b).zzb(cls);
                if ((zzb.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (oqh.class.isAssignableFrom(cls)) {
                        j = new fsh(nsh.c, iqh.a, zzb.a);
                    } else {
                        wsh wshVar = nsh.b;
                        hqh hqhVar = iqh.b;
                        if (hqhVar != null) {
                            j = new fsh(wshVar, hqhVar, zzb.a);
                        } else {
                            dld.b("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else if (oqh.class.isAssignableFrom(cls)) {
                    if (zzb.a() - 1 != 1) {
                        int i = hsh.a;
                        prh prhVar = rrh.b;
                        wsh wshVar2 = nsh.c;
                        hqh hqhVar2 = iqh.a;
                        int i2 = vrh.a;
                        j = esh.j(zzb, prhVar, wshVar2, hqhVar2);
                    } else {
                        int i3 = hsh.a;
                        prh prhVar2 = rrh.b;
                        wsh wshVar3 = nsh.c;
                        int i4 = vrh.a;
                        j = esh.j(zzb, prhVar2, wshVar3, null);
                    }
                } else if (zzb.a() - 1 != 1) {
                    int i5 = hsh.a;
                    nrh nrhVar = rrh.a;
                    wsh wshVar4 = nsh.b;
                    hqh hqhVar3 = iqh.b;
                    if (hqhVar3 != null) {
                        int i6 = vrh.a;
                        j = esh.j(zzb, nrhVar, wshVar4, hqhVar3);
                    } else {
                        dld.b("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    int i7 = hsh.a;
                    nrh nrhVar2 = rrh.a;
                    wsh wshVar5 = nsh.b;
                    int i8 = vrh.a;
                    j = esh.j(zzb, nrhVar2, wshVar5, null);
                }
                msh mshVar2 = (msh) concurrentHashMap.putIfAbsent(cls, j);
                if (mshVar2 == null) {
                    return j;
                }
                return mshVar2;
            }
            return mshVar;
        }
        yaf.i("messageType");
        return null;
    }
}
