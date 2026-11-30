package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class eaf extends imf {
    private static final mmf zzb = new Object();
    private static final eaf zzd;
    private int zze;
    private xaf zzf;
    private sff zzg;
    private qmf zzh = eof.d;
    private lmf zzi = jmf.d;

    static {
        eaf eafVar = new eaf();
        zzd = eafVar;
        imf.e(eaf.class, eafVar);
    }

    public static baf l() {
        return (baf) zzd.j();
    }

    public static void m(eaf eafVar, xaf xafVar) {
        eafVar.zzf = xafVar;
        eafVar.zze |= 1;
    }

    public static void n(eaf eafVar, ArrayList arrayList) {
        int i;
        lmf lmfVar = eafVar.zzi;
        if (!((ykf) lmfVar).a) {
            int size = lmfVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            jmf jmfVar = (jmf) lmfVar;
            if (i >= jmfVar.c) {
                eafVar.zzi = new jmf(Arrays.copyOf(jmfVar.b, i), jmfVar.c, true);
            } else {
                q09.c();
                return;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((jmf) eafVar.zzi).zzh(((y8f) obj).a);
        }
    }

    @Override
    public final Object h(int i, imf imfVar) {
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
                    return new hmf(zzd);
                }
                return new eaf();
            }
            return new fof(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", mff.class, "zzi", w6f.E});
        }
        return (byte) 1;
    }
}
