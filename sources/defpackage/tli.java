package defpackage;
public final class tli extends asi {
    private static final tli zzb;
    private int zzd;
    private long zze;
    private gsi zzf;
    private gsi zzg;

    static {
        tli tliVar = new tli();
        zzb = tliVar;
        asi.e(tli.class, tliVar);
    }

    public tli() {
        eti etiVar = eti.d;
        this.zzf = etiVar;
        this.zzg = etiVar;
    }

    @Override
    public final Object h(int i, asi asiVar) {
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
                    return new zri(zzb);
                }
                return new tli();
            }
            return new xti(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001စ\u0000\u0002\u0017\u0003\u0017", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        return (byte) 1;
    }
}
