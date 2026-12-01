package defpackage;

import java.util.List;
public final class qbe extends wxe {
    private static final qbe zzl;
    private static volatile l6f zzm;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private tze zzf;
    private int zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private tze zzk;

    static {
        qbe qbeVar = new qbe();
        zzl = qbeVar;
        wxe.g(qbe.class, qbeVar);
    }

    public qbe() {
        c7f c7fVar = c7f.d;
        this.zzf = c7fVar;
        this.zzh = "";
        this.zzk = c7fVar;
    }

    public static pbe m() {
        return (pbe) ((sxe) zzl.d(5));
    }

    @Override
    public final Object d(int i) {
        l6f l6fVar;
        switch (uce.a[i - 1]) {
            case 1:
                return new qbe();
            case 2:
                return new sxe(zzl);
            case 3:
                return new a7f(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", kde.c, "zzh", "zzi", "zzj", "zzk", ece.class});
            case 4:
                return zzl;
            case 5:
                l6f l6fVar2 = zzm;
                if (l6fVar2 == null) {
                    synchronized (qbe.class) {
                        l6f l6fVar3 = zzm;
                        l6fVar = l6fVar3;
                        if (l6fVar3 == null) {
                            ?? obj = new Object();
                            zzm = obj;
                            l6fVar = obj;
                        }
                    }
                    return l6fVar;
                }
                return l6fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                s5d.b();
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
        tze tzeVar = this.zzk;
        if (!tzeVar.zza()) {
            int size = tzeVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzk = tzeVar.zza(i);
        }
        yne.a(list, this.zzk);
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
