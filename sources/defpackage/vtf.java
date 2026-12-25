package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class vtf extends y5g {
    private static final c6g zzb = new bvd((byte) 4);
    private static final vtf zzd;
    private int zze;
    private nuf zzf;
    private izf zzg;
    private g6g zzh = u7g.d;
    private b6g zzi = z5g.d;

    static {
        vtf vtfVar = new vtf();
        zzd = vtfVar;
        y5g.e(vtf.class, vtfVar);
    }

    public static stf l() {
        return (stf) zzd.j();
    }

    public static void m(vtf vtfVar, nuf nufVar) {
        vtfVar.zzf = nufVar;
        vtfVar.zze |= 1;
    }

    public static void n(vtf vtfVar, ArrayList arrayList) {
        int i;
        b6g b6gVar = vtfVar.zzi;
        if (!((o4g) b6gVar).a) {
            int size = b6gVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            z5g z5gVar = (z5g) b6gVar;
            if (i >= z5gVar.c) {
                vtfVar.zzi = new z5g(Arrays.copyOf(z5gVar.b, i), z5gVar.c, true);
            } else {
                qe8.d();
                return;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((z5g) vtfVar.zzi).zzh(((osf) obj).a);
        }
    }

    @Override
    public final Object h(int i, y5g y5gVar) {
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
                    return new x5g(zzd);
                }
                return new vtf();
            }
            return new v7g(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", czf.class, "zzi", twf.H});
        }
        return (byte) 1;
    }
}
