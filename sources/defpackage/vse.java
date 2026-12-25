package defpackage;

import java.util.ArrayList;
public final class vse extends sef {
    private static final vse zzg;
    private static volatile hnf zzh;
    private int zzc;
    private yse zzd;
    private ate zze;
    private pgf zzf = ynf.d;

    static {
        vse vseVar = new vse();
        zzg = vseVar;
        sef.g(vse.class, vseVar);
    }

    public static use l() {
        return (use) ((oef) zzg.d(5));
    }

    @Override
    public final Object d(int i) {
        hnf hnfVar;
        switch (ste.a[i - 1]) {
            case 1:
                return new vse();
            case 2:
                return new oef(zzg);
            case 3:
                return new wnf(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", ose.class});
            case 4:
                return zzg;
            case 5:
                hnf hnfVar2 = zzh;
                if (hnfVar2 == null) {
                    synchronized (vse.class) {
                        hnf hnfVar3 = zzh;
                        hnfVar = hnfVar3;
                        if (hnfVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
                            hnfVar = obj;
                        }
                    }
                    return hnfVar;
                }
                return hnfVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                pod.b();
                break;
        }
        return null;
    }

    public final void j(yse yseVar) {
        this.zzd = yseVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        int i;
        pgf pgfVar = this.zzf;
        if (!pgfVar.zza()) {
            int size = pgfVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzf = pgfVar.zza(i);
        }
        v4f.a(arrayList, this.zzf);
    }
}
