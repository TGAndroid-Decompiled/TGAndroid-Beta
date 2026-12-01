package defpackage;
public final class n1f extends mce {
    private static final n1f zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        ?? mceVar = new mce();
        zzb = mceVar;
        mce.k(n1f.class, mceVar);
    }

    public static void n(n1f n1fVar, boolean z) {
        n1fVar.zzd |= 8;
        n1fVar.zzh = z;
    }

    public static void o(n1f n1fVar, int i) {
        n1fVar.zzd |= 16;
        n1fVar.zzi = i;
    }

    public static void p(n1f n1fVar, long j) {
        n1fVar.zzd |= 4;
        n1fVar.zzg = j;
    }

    public static void q(n1f n1fVar) {
        n1fVar.zzd |= 2;
        n1fVar.zzf = true;
    }

    public static f1f r() {
        return (f1f) zzb.f();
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
                    return new oae(zzb);
                }
                return new mce();
            }
            return new ele(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
