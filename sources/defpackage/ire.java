package defpackage;

import java.util.List;
public final class ire extends odf {
    private static final ire zzl;
    private static volatile dmf zzm;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private lff zzf;
    private int zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private lff zzk;

    static {
        ire ireVar = new ire();
        zzl = ireVar;
        odf.g(ire.class, ireVar);
    }

    public ire() {
        umf umfVar = umf.d;
        this.zzf = umfVar;
        this.zzh = "";
        this.zzk = umfVar;
    }

    public static hre m() {
        return (hre) ((kdf) zzl.d(5));
    }

    @Override
    public final Object d(int i) {
        dmf dmfVar;
        switch (mse.a[i - 1]) {
            case 1:
                return new ire();
            case 2:
                return new kdf(zzl);
            case 3:
                return new smf(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", cte.c, "zzh", "zzi", "zzj", "zzk", wre.class});
            case 4:
                return zzl;
            case 5:
                dmf dmfVar2 = zzm;
                if (dmfVar2 == null) {
                    synchronized (ire.class) {
                        dmf dmfVar3 = zzm;
                        dmfVar = dmfVar3;
                        if (dmfVar3 == null) {
                            ?? obj = new Object();
                            zzm = obj;
                            dmfVar = obj;
                        }
                    }
                    return dmfVar;
                }
                return dmfVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                hpd.a();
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
        lff lffVar = this.zzk;
        if (!lffVar.zza()) {
            int size = lffVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzk = lffVar.zza(i);
        }
        r3f.a(list, this.zzk);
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
