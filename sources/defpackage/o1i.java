package defpackage;
public final class o1i extends ofh {
    private static final o1i zzb;
    private int zzd;
    private mgh zze = ynh.e;
    private String zzf = "";
    private boolean zzg;

    static {
        o1i o1iVar = new o1i();
        zzb = o1iVar;
        ofh.k(o1i.class, o1iVar);
    }

    public static void n(o1i o1iVar, boolean z) {
        o1iVar.zzd |= 2;
        o1iVar.zzg = z;
    }

    public static o1i o() {
        return zzb;
    }

    @Override
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 == 5) {
                            return zzb;
                        }
                        throw null;
                    }
                    return new qdh(zzb);
                }
                return new o1i();
            }
            return new eoh(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", e1i.class, "zzf", "zzg"});
        }
        return (byte) 1;
    }
}
