package defpackage;
public final class nmh extends oqh {
    private static final nmh zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private wqh zzg;
    private wqh zzh;
    private int zzi;

    static {
        nmh nmhVar = new nmh();
        zzb = nmhVar;
        oqh.e(nmh.class, nmhVar);
    }

    public nmh() {
        ksh kshVar = ksh.d;
        this.zzg = kshVar;
        this.zzh = kshVar;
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
                return new nmh();
            }
            return new lsh(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003\u001b\u0004\u001b\u0005᠌\u0002", new Object[]{"zzd", "zze", ju7.x, "zzf", yhg.x, "zzg", aih.class, "zzh", aih.class, "zzi", ju7.n});
        }
        return (byte) 1;
    }
}
