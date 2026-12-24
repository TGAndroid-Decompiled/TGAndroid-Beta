package defpackage;

import java.util.ArrayList;
public final class ske extends p6f {
    private static final ske zzg;
    private static volatile fff zzh;
    private int zzc;
    private vke zzd;
    private xke zze;
    private m8f zzf = wff.d;

    static {
        ske skeVar = new ske();
        zzg = skeVar;
        p6f.g(ske.class, skeVar);
    }

    public static rke l() {
        return (rke) ((l6f) zzg.d(5));
    }

    @Override
    public final Object d(int i) {
        fff fffVar;
        switch (ple.a[i - 1]) {
            case 1:
                return new ske();
            case 2:
                return new l6f(zzg);
            case 3:
                return new uff(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", lke.class});
            case 4:
                return zzg;
            case 5:
                fff fffVar2 = zzh;
                if (fffVar2 == null) {
                    synchronized (ske.class) {
                        fff fffVar3 = zzh;
                        fffVar = fffVar3;
                        if (fffVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
                            fffVar = obj;
                        }
                    }
                    return fffVar;
                }
                return fffVar2;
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
        m8f m8fVar = this.zzf;
        if (!m8fVar.zza()) {
            int size = m8fVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzf = m8fVar.zza(i);
        }
        swe.a(arrayList, this.zzf);
    }
}
