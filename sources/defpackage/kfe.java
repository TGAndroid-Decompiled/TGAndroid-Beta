package defpackage;

import java.util.ArrayList;
public final class kfe extends j1f {
    private static final kfe zzg;
    private static volatile z9f zzh;
    private int zzc;
    private nfe zzd;
    private pfe zze;
    private g3f zzf = qaf.d;

    static {
        kfe kfeVar = new kfe();
        zzg = kfeVar;
        j1f.g(kfe.class, kfeVar);
    }

    public static jfe l() {
        return (jfe) ((f1f) zzg.d(5));
    }

    @Override
    public final Object d(int i) {
        z9f z9fVar;
        switch (hge.a[i - 1]) {
            case 1:
                return new kfe();
            case 2:
                return new f1f(zzg);
            case 3:
                return new oaf(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", dfe.class});
            case 4:
                return zzg;
            case 5:
                z9f z9fVar2 = zzh;
                if (z9fVar2 == null) {
                    synchronized (kfe.class) {
                        z9f z9fVar3 = zzh;
                        z9fVar = z9fVar3;
                        if (z9fVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
                            z9fVar = obj;
                        }
                    }
                    return z9fVar;
                }
                return z9fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                c9d.b();
                break;
        }
        return null;
    }

    public final void j(nfe nfeVar) {
        this.zzd = nfeVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        int i;
        g3f g3fVar = this.zzf;
        if (!g3fVar.zza()) {
            int size = g3fVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzf = g3fVar.zza(i);
        }
        lre.a(arrayList, this.zzf);
    }
}
