package defpackage;
public final class j1f extends ice {
    private static final j1f zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        ?? iceVar = new ice();
        zzb = iceVar;
        ice.k(j1f.class, iceVar);
    }

    public static void n(j1f j1fVar, boolean z) {
        j1fVar.zzd |= 8;
        j1fVar.zzh = z;
    }

    public static void o(j1f j1fVar, int i) {
        j1fVar.zzd |= 16;
        j1fVar.zzi = i;
    }

    public static void p(j1f j1fVar, long j) {
        j1fVar.zzd |= 4;
        j1fVar.zzg = j;
    }

    public static void q(j1f j1fVar) {
        j1fVar.zzd |= 2;
        j1fVar.zzf = true;
    }

    public static b1f r() {
        return (b1f) zzb.f();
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
            return new ale(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
