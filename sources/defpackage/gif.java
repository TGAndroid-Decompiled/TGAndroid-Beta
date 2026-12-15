package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class gif extends luf {
    private static final puf zzb = new Object();
    private static final gif zzd;
    private int zze;
    private zif zzf;
    private unf zzg;
    private tuf zzh = hwf.d;
    private ouf zzi = muf.d;

    static {
        gif gifVar = new gif();
        zzd = gifVar;
        luf.e(gif.class, gifVar);
    }

    public static dif l() {
        return (dif) zzd.j();
    }

    public static void m(gif gifVar, zif zifVar) {
        gifVar.zzf = zifVar;
        gifVar.zze |= 1;
    }

    public static void n(gif gifVar, ArrayList arrayList) {
        int i;
        ouf oufVar = gifVar.zzi;
        if (!((btf) oufVar).a) {
            int size = oufVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            muf mufVar = (muf) oufVar;
            if (i >= mufVar.c) {
                gifVar.zzi = new muf(Arrays.copyOf(mufVar.b, i), mufVar.c, true);
            } else {
                id8.h();
                return;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((muf) gifVar.zzi).zzh(((ahf) obj).a);
        }
    }

    @Override
    public final Object h(int i, luf lufVar) {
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
                    return new kuf(zzd);
                }
                return new gif();
            }
            return new iwf(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", onf.class, "zzi", yef.E});
        }
        return (byte) 1;
    }
}
