package defpackage;

import java.util.List;
public final class ahe extends f3f {
    private static final ahe zzl;
    private static volatile vbf zzm;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private c5f zzf;
    private int zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private c5f zzk;

    static {
        ahe aheVar = new ahe();
        zzl = aheVar;
        f3f.g(ahe.class, aheVar);
    }

    public ahe() {
        mcf mcfVar = mcf.d;
        this.zzf = mcfVar;
        this.zzh = "";
        this.zzk = mcfVar;
    }

    public static zge m() {
        return (zge) ((b3f) zzl.d(5));
    }

    @Override
    public final Object d(int i) {
        vbf vbfVar;
        switch (eie.a[i - 1]) {
            case 1:
                return new ahe();
            case 2:
                return new b3f(zzl);
            case 3:
                return new kcf(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", uie.c, "zzh", "zzi", "zzj", "zzk", ohe.class});
            case 4:
                return zzl;
            case 5:
                vbf vbfVar2 = zzm;
                if (vbfVar2 == null) {
                    synchronized (ahe.class) {
                        vbf vbfVar3 = zzm;
                        vbfVar = vbfVar3;
                        if (vbfVar3 == null) {
                            ?? obj = new Object();
                            zzm = obj;
                            vbfVar = obj;
                        }
                    }
                    return vbfVar;
                }
                return vbfVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                zad.b();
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
        c5f c5fVar = this.zzk;
        if (!c5fVar.zza()) {
            int size = c5fVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzk = c5fVar.zza(i);
        }
        ite.a(list, this.zzk);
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
