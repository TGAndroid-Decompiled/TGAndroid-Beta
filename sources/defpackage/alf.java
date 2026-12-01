package defpackage;
public final class alf extends dpf {
    private static final alf zzb;
    private int zzd;
    private int zze;
    private lpf zzf;
    private lpf zzg;
    private int zzh;

    static {
        alf alfVar = new alf();
        zzb = alfVar;
        dpf.e(alf.class, alfVar);
    }

    public alf() {
        zqf zqfVar = zqf.d;
        this.zzf = zqfVar;
        this.zzg = zqfVar;
    }

    @Override
    public final Object h(int i, dpf dpfVar) {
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
                    return new cpf(zzb);
                }
                return new alf();
            }
            return new arf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001᠌\u0000\u0002\u001b\u0003\u001b\u0004င\u0001", new Object[]{"zzd", "zze", mof.x, "zzf", gjf.class, "zzg", gjf.class, "zzh"});
        }
        return (byte) 1;
    }
}
