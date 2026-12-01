package defpackage;
public final class j0f extends mce {
    private static final j0f zzb;
    private int zzd;
    private ote zze;
    private long zzf;

    static {
        ?? mceVar = new mce();
        zzb = mceVar;
        mce.k(j0f.class, mceVar);
    }

    public static void n(j0f j0fVar, ote oteVar) {
        j0fVar.zze = oteVar;
        j0fVar.zzd |= 1;
    }

    public static void o(j0f j0fVar, long j) {
        j0fVar.zzd |= 2;
        j0fVar.zzf = j;
    }

    public static yze p() {
        return (yze) zzb.f();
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
            return new ele(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
