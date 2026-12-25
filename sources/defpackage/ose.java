package defpackage;

import java.util.List;
public final class ose extends sef {
    private static final ose zzl;
    private static volatile hnf zzm;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private pgf zzf;
    private int zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private pgf zzk;

    static {
        ose oseVar = new ose();
        zzl = oseVar;
        sef.g(ose.class, oseVar);
    }

    public ose() {
        ynf ynfVar = ynf.d;
        this.zzf = ynfVar;
        this.zzh = "";
        this.zzk = ynfVar;
    }

    public static nse m() {
        return (nse) ((oef) zzl.d(5));
    }

    @Override
    public final Object d(int i) {
        hnf hnfVar;
        switch (ste.a[i - 1]) {
            case 1:
                return new ose();
            case 2:
                return new oef(zzl);
            case 3:
                return new wnf(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", iue.c, "zzh", "zzi", "zzj", "zzk", cte.class});
            case 4:
                return zzl;
            case 5:
                hnf hnfVar2 = zzm;
                if (hnfVar2 == null) {
                    synchronized (ose.class) {
                        hnf hnfVar3 = zzm;
                        hnfVar = hnfVar3;
                        if (hnfVar3 == null) {
                            ?? obj = new Object();
                            zzm = obj;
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

    public final void j(long j) {
        this.zzc |= 16;
        this.zzi = j;
    }

    public final void k(List list) {
        int i;
        pgf pgfVar = this.zzk;
        if (!pgfVar.zza()) {
            int size = pgfVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzk = pgfVar.zza(i);
        }
        v4f.a(list, this.zzk);
    }

    public final void l(String str) {
        str.getClass();
        this.zzc |= 1;
        this.zzd = str;
    }

    public final void n(long j) {
        this.zzc |= 32;
        this.zzj = j;
    }
}
