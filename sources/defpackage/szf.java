package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class szf {
    public static final szf c = new szf();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final mnd a = new mnd((byte) 2);

    public final vzf a(Class cls) {
        boolean z;
        vzf j;
        Class cls2;
        Charset charset = gyf.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            vzf vzfVar = (vzf) concurrentHashMap.get(cls);
            if (vzfVar == null) {
                Class cls3 = wzf.a;
                if (!xxf.class.isAssignableFrom(cls) && (cls2 = wzf.a) != null && !cls2.isAssignableFrom(cls)) {
                    vi6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                uzf zzb = ((czf) this.a.b).zzb(cls);
                if ((zzb.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (xxf.class.isAssignableFrom(cls)) {
                        j = new ozf(wzf.c, rxf.a, zzb.a);
                    } else {
                        f0g f0gVar = wzf.b;
                        qxf qxfVar = rxf.b;
                        if (qxfVar != null) {
                            j = new ozf(f0gVar, qxfVar, zzb.a);
                        } else {
                            cub.b("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else if (xxf.class.isAssignableFrom(cls)) {
                    if (zzb.a() - 1 != 1) {
                        int i = qzf.a;
                        yyf yyfVar = azf.b;
                        f0g f0gVar2 = wzf.c;
                        qxf qxfVar2 = rxf.a;
                        int i2 = ezf.a;
                        j = nzf.j(zzb, yyfVar, f0gVar2, qxfVar2);
                    } else {
                        int i3 = qzf.a;
                        yyf yyfVar2 = azf.b;
                        f0g f0gVar3 = wzf.c;
                        int i4 = ezf.a;
                        j = nzf.j(zzb, yyfVar2, f0gVar3, null);
                    }
                } else if (zzb.a() - 1 != 1) {
                    int i5 = qzf.a;
                    wyf wyfVar = azf.a;
                    f0g f0gVar4 = wzf.b;
                    qxf qxfVar3 = rxf.b;
                    if (qxfVar3 != null) {
                        int i6 = ezf.a;
                        j = nzf.j(zzb, wyfVar, f0gVar4, qxfVar3);
                    } else {
                        cub.b("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    int i7 = qzf.a;
                    wyf wyfVar2 = azf.a;
                    f0g f0gVar5 = wzf.b;
                    int i8 = ezf.a;
                    j = nzf.j(zzb, wyfVar2, f0gVar5, null);
                }
                vzf vzfVar2 = (vzf) concurrentHashMap.putIfAbsent(cls, j);
                if (vzfVar2 == null) {
                    return j;
                }
                return vzfVar2;
            }
            return vzfVar;
        }
        hed.e("messageType");
        return null;
    }
}
