package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class qaf extends umf {
    private static final ymf zzb = new Object();
    private static final qaf zzd;
    private int zze;
    private jbf zzf;
    private egf zzg;
    private cnf zzh = qof.d;
    private xmf zzi = vmf.d;

    static {
        qaf qafVar = new qaf();
        zzd = qafVar;
        umf.e(qaf.class, qafVar);
    }

    public static naf l() {
        return (naf) zzd.j();
    }

    public static void m(qaf qafVar, jbf jbfVar) {
        qafVar.zzf = jbfVar;
        qafVar.zze |= 1;
    }

    public static void n(qaf qafVar, ArrayList arrayList) {
        int i;
        xmf xmfVar = qafVar.zzi;
        if (!((klf) xmfVar).a) {
            int size = xmfVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            vmf vmfVar = (vmf) xmfVar;
            if (i >= vmfVar.c) {
                qafVar.zzi = new vmf(Arrays.copyOf(vmfVar.b, i), vmfVar.c, true);
            } else {
                vr8.c();
                return;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((vmf) qafVar.zzi).zzh(((k9f) obj).a);
        }
    }

    @Override
    public final Object h(int i, umf umfVar) {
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
                    return new tmf(zzd);
                }
                return new qaf();
            }
            return new rof(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", yff.class, "zzi", i7f.E});
        }
        return (byte) 1;
    }
}
