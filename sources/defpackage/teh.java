package defpackage;

import java.util.List;
public final class teh extends w0i {
    private static final teh zzl;
    private static volatile m9i zzm;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private u2i zzf;
    private int zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private u2i zzk;

    static {
        teh tehVar = new teh();
        zzl = tehVar;
        w0i.g(teh.class, tehVar);
    }

    public teh() {
        dai daiVar = dai.d;
        this.zzf = daiVar;
        this.zzh = "";
        this.zzk = daiVar;
    }

    public static seh m() {
        return (seh) ((s0i) zzl.d(5));
    }

    @Override
    public final Object d(int i) {
        m9i m9iVar;
        switch (xfh.a[i - 1]) {
            case 1:
                return new teh();
            case 2:
                return new s0i(zzl);
            case 3:
                return new bai(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", ngh.c, "zzh", "zzi", "zzj", "zzk", hfh.class});
            case 4:
                return zzl;
            case 5:
                m9i m9iVar2 = zzm;
                if (m9iVar2 == null) {
                    synchronized (teh.class) {
                        m9i m9iVar3 = zzm;
                        m9iVar = m9iVar3;
                        if (m9iVar3 == null) {
                            ?? obj = new Object();
                            zzm = obj;
                            m9iVar = obj;
                        }
                    }
                    return m9iVar;
                }
                return m9iVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                scg.a();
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
        u2i u2iVar = this.zzk;
        if (!u2iVar.zza()) {
            int size = u2iVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzk = u2iVar.zza(i);
        }
        zqh.a(list, this.zzk);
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
