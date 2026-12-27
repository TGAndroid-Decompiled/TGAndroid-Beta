package defpackage;
public final class vlh extends oqh {
    private static final vlh zzb;
    private int zzd;
    private String zze = "";
    private wqh zzf;
    private wqh zzg;
    private boolean zzh;

    static {
        vlh vlhVar = new vlh();
        zzb = vlhVar;
        oqh.e(vlh.class, vlhVar);
    }

    public vlh() {
        ksh kshVar = ksh.d;
        this.zzf = kshVar;
        this.zzg = kshVar;
    }

    @Override
    public final Object h(int i, oqh oqhVar) {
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
                    return new nqh(zzb);
                }
                return new vlh();
            }
            return new lsh(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001", new Object[]{"zzd", "zze", "zzf", xih.class, "zzg", aih.class, "zzh"});
        }
        return (byte) 1;
    }
}
