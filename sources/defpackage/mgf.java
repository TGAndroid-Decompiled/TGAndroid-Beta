package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class mgf extends qsf {
    private static final usf zzb = new Object();
    private static final mgf zzd;
    private int zze;
    private fhf zzf;
    private amf zzg;
    private ysf zzh = muf.d;
    private tsf zzi = rsf.d;

    static {
        mgf mgfVar = new mgf();
        zzd = mgfVar;
        qsf.e(mgf.class, mgfVar);
    }

    public static jgf l() {
        return (jgf) zzd.j();
    }

    public static void m(mgf mgfVar, fhf fhfVar) {
        mgfVar.zzf = fhfVar;
        mgfVar.zze |= 1;
    }

    public static void n(mgf mgfVar, ArrayList arrayList) {
        int i;
        tsf tsfVar = mgfVar.zzi;
        if (!((grf) tsfVar).a) {
            int size = tsfVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            rsf rsfVar = (rsf) tsfVar;
            if (i >= rsfVar.c) {
                mgfVar.zzi = new rsf(Arrays.copyOf(rsfVar.b, i), rsfVar.c, true);
            } else {
                mc8.i();
                return;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((rsf) mgfVar.zzi).zzh(((gff) obj).a);
        }
    }

    @Override
    public final Object h(int i, qsf qsfVar) {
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
                    return new psf(zzd);
                }
                return new mgf();
            }
            return new nuf(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", ulf.class, "zzi", edf.E});
        }
        return (byte) 1;
    }
}
