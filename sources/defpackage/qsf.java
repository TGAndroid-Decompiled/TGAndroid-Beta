package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class qsf extends v4g {
    private static final z4g zzb = new xtd((byte) 4);
    private static final qsf zzd;
    private int zze;
    private jtf zzf;
    private eyf zzg;
    private d5g zzh = r6g.d;
    private y4g zzi = w4g.d;

    static {
        qsf qsfVar = new qsf();
        zzd = qsfVar;
        v4g.e(qsf.class, qsfVar);
    }

    public static osf l() {
        return (osf) zzd.j();
    }

    public static void m(qsf qsfVar, jtf jtfVar) {
        qsfVar.zzf = jtfVar;
        qsfVar.zze |= 1;
    }

    public static void n(qsf qsfVar, ArrayList arrayList) {
        int i;
        y4g y4gVar = qsfVar.zzi;
        if (!((l3g) y4gVar).a) {
            int size = y4gVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            w4g w4gVar = (w4g) y4gVar;
            if (i >= w4gVar.c) {
                qsfVar.zzi = new w4g(Arrays.copyOf(w4gVar.b, i), w4gVar.c, true);
            } else {
                ce8.d();
                return;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((w4g) qsfVar.zzi).zzh(((krf) obj).a);
        }
    }

    @Override
    public final Object h(int i, v4g v4gVar) {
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
                    return new u4g(zzd);
                }
                return new qsf();
            }
            return new s6g(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", yxf.class, "zzi", pvf.H});
        }
        return (byte) 1;
    }
}
