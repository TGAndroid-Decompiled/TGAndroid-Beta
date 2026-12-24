package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class dvf extends h7g {
    private static final l7g zzb = new kwd((byte) 4);
    private static final dvf zzd;
    private int zze;
    private wvf zzf;
    private r0g zzg;
    private p7g zzh = d9g.d;
    private k7g zzi = i7g.d;

    static {
        dvf dvfVar = new dvf();
        zzd = dvfVar;
        h7g.e(dvf.class, dvfVar);
    }

    public static bvf l() {
        return (bvf) zzd.j();
    }

    public static void m(dvf dvfVar, wvf wvfVar) {
        dvfVar.zzf = wvfVar;
        dvfVar.zze |= 1;
    }

    public static void n(dvf dvfVar, ArrayList arrayList) {
        int i;
        k7g k7gVar = dvfVar.zzi;
        if (!((x5g) k7gVar).a) {
            int size = k7gVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            i7g i7gVar = (i7g) k7gVar;
            if (i >= i7gVar.c) {
                dvfVar.zzi = new i7g(Arrays.copyOf(i7gVar.b, i), i7gVar.c, true);
            } else {
                qf8.d();
                return;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((i7g) dvfVar.zzi).zzh(((xtf) obj).a);
        }
    }

    @Override
    public final Object h(int i, h7g h7gVar) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            return null;
                        }
                        return zzd;
                    }
                    return new g7g(zzd);
                }
                return new dvf();
            }
            return new e9g(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", l0g.class, "zzi", cyf.H});
        }
        return (byte) 1;
    }
}
