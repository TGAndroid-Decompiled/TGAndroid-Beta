package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class iif extends nuf {
    private static final ruf zzb = new Object();
    private static final iif zzd;
    private int zze;
    private bjf zzf;
    private wnf zzg;
    private vuf zzh = jwf.d;
    private quf zzi = ouf.d;

    static {
        iif iifVar = new iif();
        zzd = iifVar;
        nuf.e(iif.class, iifVar);
    }

    public static fif l() {
        return (fif) zzd.j();
    }

    public static void m(iif iifVar, bjf bjfVar) {
        iifVar.zzf = bjfVar;
        iifVar.zze |= 1;
    }

    public static void n(iif iifVar, ArrayList arrayList) {
        int i;
        quf qufVar = iifVar.zzi;
        if (!((dtf) qufVar).a) {
            int size = qufVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            ouf oufVar = (ouf) qufVar;
            if (i >= oufVar.c) {
                iifVar.zzi = new ouf(Arrays.copyOf(oufVar.b, i), oufVar.c, true);
            } else {
                jd8.h();
                return;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((ouf) iifVar.zzi).zzh(((chf) obj).a);
        }
    }

    @Override
    public final Object h(int i, nuf nufVar) {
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
                    return new muf(zzd);
                }
                return new iif();
            }
            return new kwf(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", qnf.class, "zzi", aff.E});
        }
        return (byte) 1;
    }
}
