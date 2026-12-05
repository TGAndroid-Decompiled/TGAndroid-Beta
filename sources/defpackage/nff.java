package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class nff extends rrf {
    private static final vrf zzb = new Object();
    private static final nff zzd;
    private int zze;
    private ggf zzf;
    private blf zzg;
    private zrf zzh = ntf.d;
    private urf zzi = srf.d;

    static {
        nff nffVar = new nff();
        zzd = nffVar;
        rrf.e(nff.class, nffVar);
    }

    public static kff l() {
        return (kff) zzd.j();
    }

    public static void m(nff nffVar, ggf ggfVar) {
        nffVar.zzf = ggfVar;
        nffVar.zze |= 1;
    }

    public static void n(nff nffVar, ArrayList arrayList) {
        int i;
        urf urfVar = nffVar.zzi;
        if (!((hqf) urfVar).a) {
            int size = urfVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            srf srfVar = (srf) urfVar;
            if (i >= srfVar.c) {
                nffVar.zzi = new srf(Arrays.copyOf(srfVar.b, i), srfVar.c, true);
            } else {
                ab8.i();
                return;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((srf) nffVar.zzi).zzh(((hef) obj).a);
        }
    }

    @Override
    public final Object h(int i, rrf rrfVar) {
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
                    return new qrf(zzd);
                }
                return new nff();
            }
            return new otf(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", vkf.class, "zzi", fcf.E});
        }
        return (byte) 1;
    }
}
