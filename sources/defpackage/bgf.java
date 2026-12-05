package defpackage;
public final class bgf extends rrf {
    private static final bgf zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private int zzg;
    private boolean zzh;
    private zrf zzi;
    private zrf zzj;
    private String zzk;

    static {
        bgf bgfVar = new bgf();
        zzb = bgfVar;
        rrf.e(bgf.class, bgfVar);
    }

    public bgf() {
        ntf ntfVar = ntf.d;
        this.zzi = ntfVar;
        this.zzj = ntfVar;
        this.zzk = "";
    }

    @Override
    public final Object h(int i, rrf rrfVar) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            return null;
                        }
                        return zzb;
                    }
                    return new qrf(zzb);
                }
                return new bgf();
            }
            return new otf(zzb, "\u0001\u0007\u0000\u0001\u0001\t\u0007\u0000\u0002\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003᠌\u0002\u0004ဇ\u0003\u0007\u001b\b\u001b\tဈ\u0004", new Object[]{"zzd", "zze", il7.h, "zzf", "zzg", gl2.r, "zzh", "zzi", ulf.class, "zzj", ulf.class, "zzk"});
        }
        return (byte) 1;
    }
}
