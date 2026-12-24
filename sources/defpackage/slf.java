package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class slf extends xxf {
    private static final byf zzb = new Object();
    private static final slf zzd;
    private int zze;
    private lmf zzf;
    private grf zzg;
    private fyf zzh = tzf.d;
    private ayf zzi = yxf.d;

    static {
        slf slfVar = new slf();
        zzd = slfVar;
        xxf.e(slf.class, slfVar);
    }

    public static plf l() {
        return (plf) zzd.j();
    }

    public static void m(slf slfVar, lmf lmfVar) {
        slfVar.zzf = lmfVar;
        slfVar.zze |= 1;
    }

    public static void n(slf slfVar, ArrayList arrayList) {
        int i;
        ayf ayfVar = slfVar.zzi;
        if (!((nwf) ayfVar).a) {
            int size = ayfVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            yxf yxfVar = (yxf) ayfVar;
            if (i >= yxfVar.c) {
                slfVar.zzi = new yxf(Arrays.copyOf(yxfVar.b, i), yxfVar.c, true);
            } else {
                ze8.h();
                return;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((yxf) slfVar.zzi).zzh(((mkf) obj).a);
        }
    }

    @Override
    public final Object h(int i, xxf xxfVar) {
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
                    return new wxf(zzd);
                }
                return new slf();
            }
            return new uzf(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", arf.class, "zzi", kif.E});
        }
        return (byte) 1;
    }
}
