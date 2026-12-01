package defpackage;
public final class f0f extends ice {
    private static final f0f zzb;
    private int zzd;
    private kte zze;
    private long zzf;

    static {
        ?? iceVar = new ice();
        zzb = iceVar;
        ice.k(f0f.class, iceVar);
    }

    public static void n(f0f f0fVar, kte kteVar) {
        f0fVar.zze = kteVar;
        f0fVar.zzd |= 1;
    }

    public static void o(f0f f0fVar, long j) {
        f0fVar.zzd |= 2;
        f0fVar.zzf = j;
    }

    public static uze p() {
        return (uze) zzb.f();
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
                    return new kae(zzb);
                }
                return new ice();
            }
            return new ale(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
