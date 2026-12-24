package defpackage;

import java.util.ArrayList;
public final class ske extends q6f {
    private static final ske zzg;
    private static volatile gff zzh;
    private int zzc;
    private vke zzd;
    private xke zze;
    private n8f zzf = xff.d;

    static {
        ske skeVar = new ske();
        zzg = skeVar;
        q6f.g(ske.class, skeVar);
    }

    public static rke l() {
        return (rke) ((m6f) zzg.d(5));
    }

    @Override
    public final Object d(int i) {
        gff gffVar;
        switch (ple.a[i - 1]) {
            case 1:
                return new ske();
            case 2:
                return new m6f(zzg);
            case 3:
                return new vff(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", lke.class});
            case 4:
                return zzg;
            case 5:
                gff gffVar2 = zzh;
                if (gffVar2 == null) {
                    synchronized (ske.class) {
                        gff gffVar3 = zzh;
                        gffVar = gffVar3;
                        if (gffVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
                            gffVar = obj;
                        }
                    }
                    return gffVar;
                }
                return gffVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                hed.b();
                break;
        }
        return null;
    }

    public final void j(vke vkeVar) {
        this.zzd = vkeVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        int i;
        n8f n8fVar = this.zzf;
        if (!n8fVar.zza()) {
            int size = n8fVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzf = n8fVar.zza(i);
        }
        swe.a(arrayList, this.zzf);
    }
}
