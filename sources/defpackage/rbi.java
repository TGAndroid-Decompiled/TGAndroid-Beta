package defpackage;
public final class rbi extends vgi {
    private static final rbi zzb;
    private int zzd;
    private dhi zze;
    private dhi zzf;
    private gci zzg;

    static {
        rbi rbiVar = new rbi();
        zzb = rbiVar;
        vgi.e(rbi.class, rbiVar);
    }

    public rbi() {
        rii riiVar = rii.d;
        this.zze = riiVar;
        this.zzf = riiVar;
    }

    @Override
    public final Object h(int i, vgi vgiVar) {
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
                    return new ugi(zzb);
                }
                return new rbi();
            }
            return new sii(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003ဉ\u0000", new Object[]{"zzd", "zze", pci.class, "zzf", e8i.class, "zzg"});
        }
        return (byte) 1;
    }
}
