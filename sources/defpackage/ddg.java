package defpackage;

import java.util.List;
public final class ddg extends hzg {
    private static final ddg zzl;
    private static volatile x7h zzm;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private e1h zzf;
    private int zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private e1h zzk;

    static {
        ddg ddgVar = new ddg();
        zzl = ddgVar;
        hzg.g(ddg.class, ddgVar);
    }

    public ddg() {
        o8h o8hVar = o8h.d;
        this.zzf = o8hVar;
        this.zzh = "";
        this.zzk = o8hVar;
    }

    public static cdg m() {
        return (cdg) ((dzg) zzl.d(5));
    }

    @Override
    public final Object d(int i) {
        x7h x7hVar;
        switch (heg.a[i - 1]) {
            case 1:
                return new ddg();
            case 2:
                return new dzg(zzl);
            case 3:
                return new m8h(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", xeg.c, "zzh", "zzi", "zzj", "zzk", rdg.class});
            case 4:
                return zzl;
            case 5:
                x7h x7hVar2 = zzm;
                if (x7hVar2 == null) {
                    synchronized (ddg.class) {
                        x7h x7hVar3 = zzm;
                        x7hVar = x7hVar3;
                        if (x7hVar3 == null) {
                            ?? obj = new Object();
                            zzm = obj;
                            x7hVar = obj;
                        }
                    }
                    return x7hVar;
                }
                return x7hVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                yaf.a();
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
        e1h e1hVar = this.zzk;
        if (!e1hVar.zza()) {
            int size = e1hVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzk = e1hVar.zza(i);
        }
        kpg.a(list, this.zzk);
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
