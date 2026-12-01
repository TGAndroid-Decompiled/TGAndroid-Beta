package defpackage;

import java.util.List;
public final class rbe extends xxe {
    private static final rbe zzl;
    private static volatile m6f zzm;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private uze zzf;
    private int zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private uze zzk;

    static {
        rbe rbeVar = new rbe();
        zzl = rbeVar;
        xxe.g(rbe.class, rbeVar);
    }

    public rbe() {
        d7f d7fVar = d7f.d;
        this.zzf = d7fVar;
        this.zzh = "";
        this.zzk = d7fVar;
    }

    public static qbe m() {
        return (qbe) ((txe) zzl.d(5));
    }

    @Override
    public final Object d(int i) {
        m6f m6fVar;
        switch (vce.a[i - 1]) {
            case 1:
                return new rbe();
            case 2:
                return new txe(zzl);
            case 3:
                return new b7f(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", lde.c, "zzh", "zzi", "zzj", "zzk", fce.class});
            case 4:
                return zzl;
            case 5:
                m6f m6fVar2 = zzm;
                if (m6fVar2 == null) {
                    synchronized (rbe.class) {
                        m6f m6fVar3 = zzm;
                        m6fVar = m6fVar3;
                        if (m6fVar3 == null) {
                            ?? obj = new Object();
                            zzm = obj;
                            m6fVar = obj;
                        }
                    }
                    return m6fVar;
                }
                return m6fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                u5d.b();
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
        uze uzeVar = this.zzk;
        if (!uzeVar.zza()) {
            int size = uzeVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzk = uzeVar.zza(i);
        }
        zne.a(list, this.zzk);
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
