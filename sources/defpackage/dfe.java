package defpackage;

import java.util.List;
public final class dfe extends j1f {
    private static final dfe zzl;
    private static volatile z9f zzm;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private g3f zzf;
    private int zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private g3f zzk;

    static {
        dfe dfeVar = new dfe();
        zzl = dfeVar;
        j1f.g(dfe.class, dfeVar);
    }

    public dfe() {
        qaf qafVar = qaf.d;
        this.zzf = qafVar;
        this.zzh = "";
        this.zzk = qafVar;
    }

    public static cfe m() {
        return (cfe) ((f1f) zzl.d(5));
    }

    @Override
    public final Object d(int i) {
        z9f z9fVar;
        switch (hge.a[i - 1]) {
            case 1:
                return new dfe();
            case 2:
                return new f1f(zzl);
            case 3:
                return new oaf(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", xge.c, "zzh", "zzi", "zzj", "zzk", rfe.class});
            case 4:
                return zzl;
            case 5:
                z9f z9fVar2 = zzm;
                if (z9fVar2 == null) {
                    synchronized (dfe.class) {
                        z9f z9fVar3 = zzm;
                        z9fVar = z9fVar3;
                        if (z9fVar3 == null) {
                            ?? obj = new Object();
                            zzm = obj;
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

    public final void j(long j) {
        this.zzc |= 16;
        this.zzi = j;
    }

    public final void k(List list) {
        int i;
        g3f g3fVar = this.zzk;
        if (!g3fVar.zza()) {
            int size = g3fVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzk = g3fVar.zza(i);
        }
        lre.a(list, this.zzk);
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
