package defpackage;
public final class sgf extends isf {
    private static final sgf zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private int zzg;
    private boolean zzh;
    private qsf zzi;
    private qsf zzj;
    private String zzk;

    static {
        sgf sgfVar = new sgf();
        zzb = sgfVar;
        isf.e(sgf.class, sgfVar);
    }

    public sgf() {
        euf eufVar = euf.d;
        this.zzi = eufVar;
        this.zzj = eufVar;
        this.zzk = "";
    }

    @Override
    public final Object h(int i, isf isfVar) {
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
                    return new hsf(zzb);
                }
                return new sgf();
            }
            return new fuf(zzb, "\u0001\u0007\u0000\u0001\u0001\t\u0007\u0000\u0002\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003᠌\u0002\u0004ဇ\u0003\u0007\u001b\b\u001b\tဈ\u0004", new Object[]{"zzd", "zze", hm7.h, "zzf", "zzg", pl2.r, "zzh", "zzi", lmf.class, "zzj", lmf.class, "zzk"});
        }
        return (byte) 1;
    }
}
