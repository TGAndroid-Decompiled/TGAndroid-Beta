package defpackage;
public final class uvh extends a8h {
    private static final uvh zzb;
    private int zzd;
    private aph zze;
    private long zzf;

    static {
        ?? a8hVar = new a8h();
        zzb = a8hVar;
        a8h.k(uvh.class, a8hVar);
    }

    public static void n(uvh uvhVar, aph aphVar) {
        uvhVar.zze = aphVar;
        uvhVar.zzd |= 1;
    }

    public static void o(uvh uvhVar, long j) {
        uvhVar.zzd |= 2;
        uvhVar.zzf = j;
    }

    public static jvh p() {
        return (jvh) zzb.f();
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
                    return new c6h(zzb);
                }
                return new a8h();
            }
            return new qgh(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
