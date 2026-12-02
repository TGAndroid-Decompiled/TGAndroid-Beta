package defpackage;

import java.util.List;
public final class qce extends vye {
    private static final qce zzl;
    private static volatile l7f zzm;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private s0f zzf;
    private int zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private s0f zzk;

    static {
        qce qceVar = new qce();
        zzl = qceVar;
        vye.g(qce.class, qceVar);
    }

    public qce() {
        c8f c8fVar = c8f.d;
        this.zzf = c8fVar;
        this.zzh = "";
        this.zzk = c8fVar;
    }

    public static pce m() {
        return (pce) ((rye) zzl.d(5));
    }

    @Override
    public final Object d(int i) {
        l7f l7fVar;
        switch (ude.a[i - 1]) {
            case 1:
                return new qce();
            case 2:
                return new rye(zzl);
            case 3:
                return new a8f(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", kee.c, "zzh", "zzi", "zzj", "zzk", ede.class});
            case 4:
                return zzl;
            case 5:
                l7f l7fVar2 = zzm;
                if (l7fVar2 == null) {
                    synchronized (qce.class) {
                        l7f l7fVar3 = zzm;
                        l7fVar = l7fVar3;
                        if (l7fVar3 == null) {
                            ?? obj = new Object();
                            zzm = obj;
                            l7fVar = obj;
                        }
                    }
                    return l7fVar;
                }
                return l7fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                h7d.b();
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
        s0f s0fVar = this.zzk;
        if (!s0fVar.zza()) {
            int size = s0fVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzk = s0fVar.zza(i);
        }
        yoe.a(list, this.zzk);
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
