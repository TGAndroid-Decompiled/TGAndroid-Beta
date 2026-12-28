package defpackage;
public final class vci extends vgi {
    private static final vci zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private dhi zzg;
    private dhi zzh;
    private int zzi;

    static {
        vci vciVar = new vci();
        zzb = vciVar;
        vgi.e(vci.class, vciVar);
    }

    public vci() {
        rii riiVar = rii.d;
        this.zzg = riiVar;
        this.zzh = riiVar;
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
                return new vci();
            }
            return new sii(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003\u001b\u0004\u001b\u0005᠌\u0002", new Object[]{"zzd", "zze", gn7.x, "zzf", g8h.x, "zzg", j8i.class, "zzh", j8i.class, "zzi", gn7.n});
        }
        return (byte) 1;
    }
}
