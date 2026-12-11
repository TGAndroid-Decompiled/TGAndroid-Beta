package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class egf extends isf {
    private static final msf zzb = new Object();
    private static final egf zzd;
    private int zze;
    private xgf zzf;
    private slf zzg;
    private qsf zzh = euf.d;
    private lsf zzi = jsf.d;

    static {
        egf egfVar = new egf();
        zzd = egfVar;
        isf.e(egf.class, egfVar);
    }

    public static bgf l() {
        return (bgf) zzd.j();
    }

    public static void m(egf egfVar, xgf xgfVar) {
        egfVar.zzf = xgfVar;
        egfVar.zze |= 1;
    }

    public static void n(egf egfVar, ArrayList arrayList) {
        int i;
        lsf lsfVar = egfVar.zzi;
        if (!((yqf) lsfVar).a) {
            int size = lsfVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            jsf jsfVar = (jsf) lsfVar;
            if (i >= jsfVar.c) {
                egfVar.zzi = new jsf(Arrays.copyOf(jsfVar.b, i), jsfVar.c, true);
            } else {
                dc8.i();
                return;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((jsf) egfVar.zzi).zzh(((yef) obj).a);
        }
    }

    @Override
    public final Object h(int i, isf isfVar) {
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
                    return new hsf(zzd);
                }
                return new egf();
            }
            return new fuf(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", mlf.class, "zzi", wcf.E});
        }
        return (byte) 1;
    }
}
