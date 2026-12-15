package defpackage;

import java.util.List;
public final class che extends h3f {
    private static final che zzl;
    private static volatile xbf zzm;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private e5f zzf;
    private int zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private e5f zzk;

    static {
        che cheVar = new che();
        zzl = cheVar;
        h3f.g(che.class, cheVar);
    }

    public che() {
        ocf ocfVar = ocf.d;
        this.zzf = ocfVar;
        this.zzh = "";
        this.zzk = ocfVar;
    }

    public static bhe m() {
        return (bhe) ((d3f) zzl.d(5));
    }

    @Override
    public final Object d(int i) {
        xbf xbfVar;
        switch (gie.a[i - 1]) {
            case 1:
                return new che();
            case 2:
                return new d3f(zzl);
            case 3:
                return new mcf(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", wie.c, "zzh", "zzi", "zzj", "zzk", qhe.class});
            case 4:
                return zzl;
            case 5:
                xbf xbfVar2 = zzm;
                if (xbfVar2 == null) {
                    synchronized (che.class) {
                        xbf xbfVar3 = zzm;
                        xbfVar = xbfVar3;
                        if (xbfVar3 == null) {
                            ?? obj = new Object();
                            zzm = obj;
                            xbfVar = obj;
                        }
                    }
                    return xbfVar;
                }
                return xbfVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                bbd.b();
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
        e5f e5fVar = this.zzk;
        if (!e5fVar.zza()) {
            int size = e5fVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzk = e5fVar.zza(i);
        }
        kte.a(list, this.zzk);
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
