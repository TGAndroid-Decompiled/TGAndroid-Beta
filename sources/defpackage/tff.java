package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class tff extends xrf {
    private static final bsf zzb = new Object();
    private static final tff zzd;
    private int zze;
    private mgf zzf;
    private hlf zzg;
    private fsf zzh = ttf.d;
    private asf zzi = yrf.d;

    static {
        tff tffVar = new tff();
        zzd = tffVar;
        xrf.e(tff.class, tffVar);
    }

    public static qff l() {
        return (qff) zzd.j();
    }

    public static void m(tff tffVar, mgf mgfVar) {
        tffVar.zzf = mgfVar;
        tffVar.zze |= 1;
    }

    public static void n(tff tffVar, ArrayList arrayList) {
        int i;
        asf asfVar = tffVar.zzi;
        if (!((nqf) asfVar).a) {
            int size = asfVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            yrf yrfVar = (yrf) asfVar;
            if (i >= yrfVar.c) {
                tffVar.zzi = new yrf(Arrays.copyOf(yrfVar.b, i), yrfVar.c, true);
            } else {
                hb8.i();
                return;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((yrf) tffVar.zzi).zzh(((nef) obj).a);
        }
    }

    @Override
    public final Object h(int i, xrf xrfVar) {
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
                    return new wrf(zzd);
                }
                return new tff();
            }
            return new utf(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", blf.class, "zzi", lcf.E});
        }
        return (byte) 1;
    }
}
