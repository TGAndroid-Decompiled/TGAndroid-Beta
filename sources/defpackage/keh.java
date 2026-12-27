package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class keh extends oqh {
    private static final sqh zzb = new qff((byte) 4);
    private static final keh zzd;
    private int zze;
    private cfh zzf;
    private xjh zzg;
    private wqh zzh = ksh.d;
    private rqh zzi = pqh.d;

    static {
        keh kehVar = new keh();
        zzd = kehVar;
        oqh.e(keh.class, kehVar);
    }

    public static heh l() {
        return (heh) zzd.j();
    }

    public static void m(keh kehVar, cfh cfhVar) {
        kehVar.zzf = cfhVar;
        kehVar.zze |= 1;
    }

    public static void n(keh kehVar, ArrayList arrayList) {
        int i;
        rqh rqhVar = kehVar.zzi;
        if (!((dph) rqhVar).a) {
            int size = rqhVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            pqh pqhVar = (pqh) rqhVar;
            if (i >= pqhVar.c) {
                kehVar.zzi = new pqh(Arrays.copyOf(pqhVar.b, i), pqhVar.c, true);
            } else {
                lf8.d();
                return;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((pqh) kehVar.zzi).zzh(((edh) obj).a);
        }
    }

    @Override
    public final Object h(int i, oqh oqhVar) {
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
                    return new nqh(zzd);
                }
                return new keh();
            }
            return new lsh(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", rjh.class, "zzi", ihh.H});
        }
        return (byte) 1;
    }
}
