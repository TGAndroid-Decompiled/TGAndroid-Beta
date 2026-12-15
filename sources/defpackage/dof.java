package defpackage;
public final class dof extends luf {
    private static final dof zzb;
    private int zzd;
    private long zze;
    private ruf zzf;
    private ruf zzg;

    static {
        dof dofVar = new dof();
        zzb = dofVar;
        luf.e(dof.class, dofVar);
    }

    public dof() {
        pvf pvfVar = pvf.d;
        this.zzf = pvfVar;
        this.zzg = pvfVar;
    }

    @Override
    public final Object h(int i, luf lufVar) {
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
                    return new kuf(zzb);
                }
                return new dof();
            }
            return new iwf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001စ\u0000\u0002\u0017\u0003\u0017", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        return (byte) 1;
    }
}
