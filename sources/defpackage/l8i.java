package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class l8i extends pki {
    private static final tki zzb = new vgf((byte) 5);
    private static final l8i zzd;
    private int zze;
    private e9i zzf;
    private ydi zzg;
    private xki zzh = lmi.d;
    private ski zzi = qki.d;

    static {
        l8i l8iVar = new l8i();
        zzd = l8iVar;
        pki.e(l8i.class, l8iVar);
    }

    public static i8i l() {
        return (i8i) zzd.j();
    }

    public static void m(l8i l8iVar, e9i e9iVar) {
        l8iVar.zzf = e9iVar;
        l8iVar.zze |= 1;
    }

    public static void n(l8i l8iVar, ArrayList arrayList) {
        int i;
        ski skiVar = l8iVar.zzi;
        if (!((fji) skiVar).a) {
            int size = skiVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            qki qkiVar = (qki) skiVar;
            if (i >= qkiVar.c) {
                l8iVar.zzi = new qki(Arrays.copyOf(qkiVar.b, i), qkiVar.c, true);
            } else {
                s98.d();
                return;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((qki) l8iVar.zzi).zzh(((f7i) obj).a);
        }
    }

    @Override
    public final Object h(int i, pki pkiVar) {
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
                    return new oki(zzd);
                }
                return new l8i();
            }
            return new mmi(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", sdi.class, "zzi", jbi.H});
        }
        return (byte) 1;
    }
}
