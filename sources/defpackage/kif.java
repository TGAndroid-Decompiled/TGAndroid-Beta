package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class kif extends puf {
    private static final tuf zzb = new Object();
    private static final kif zzd;
    private int zze;
    private djf zzf;
    private ynf zzg;
    private xuf zzh = lwf.d;
    private suf zzi = quf.d;

    static {
        kif kifVar = new kif();
        zzd = kifVar;
        puf.e(kif.class, kifVar);
    }

    public static hif l() {
        return (hif) zzd.j();
    }

    public static void m(kif kifVar, djf djfVar) {
        kifVar.zzf = djfVar;
        kifVar.zze |= 1;
    }

    public static void n(kif kifVar, ArrayList arrayList) {
        int i;
        suf sufVar = kifVar.zzi;
        if (!((ftf) sufVar).a) {
            int size = sufVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            quf qufVar = (quf) sufVar;
            if (i >= qufVar.c) {
                kifVar.zzi = new quf(Arrays.copyOf(qufVar.b, i), qufVar.c, true);
            } else {
                ld8.h();
                return;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((quf) kifVar.zzi).zzh(((ehf) obj).a);
        }
    }

    @Override
    public final Object h(int i, puf pufVar) {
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
                    return new ouf(zzd);
                }
                return new kif();
            }
            return new mwf(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", snf.class, "zzi", cff.E});
        }
        return (byte) 1;
    }
}
