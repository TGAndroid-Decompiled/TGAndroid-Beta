package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class vcf extends zof {
    private static final dpf zzb = new Object();
    private static final vcf zzd;
    private int zze;
    private odf zzf;
    private jif zzg;
    private hpf zzh = vqf.d;
    private cpf zzi = apf.d;

    static {
        vcf vcfVar = new vcf();
        zzd = vcfVar;
        zof.e(vcf.class, vcfVar);
    }

    public static scf l() {
        return (scf) zzd.j();
    }

    public static void m(vcf vcfVar, odf odfVar) {
        vcfVar.zzf = odfVar;
        vcfVar.zze |= 1;
    }

    public static void n(vcf vcfVar, ArrayList arrayList) {
        int i;
        cpf cpfVar = vcfVar.zzi;
        if (!((pnf) cpfVar).a) {
            int size = cpfVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            apf apfVar = (apf) cpfVar;
            if (i >= apfVar.c) {
                vcfVar.zzi = new apf(Arrays.copyOf(apfVar.b, i), apfVar.c, true);
            } else {
                we8.d();
                return;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ((apf) vcfVar.zzi).zzh(((pbf) obj).a);
        }
    }

    @Override
    public final Object h(int i, zof zofVar) {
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
                    return new yof(zzd);
                }
                return new vcf();
            }
            return new wqf(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", dif.class, "zzi", n9f.E});
        }
        return (byte) 1;
    }
}
