package defpackage;
public final class mte extends kde {
    private static final mte zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        mte mteVar = new mte();
        zzb = mteVar;
        kde.k(mte.class, mteVar);
    }

    public static void o(mte mteVar, kve kveVar) {
        mteVar.zzh = kveVar.a;
        mteVar.zzd |= 2;
    }

    public static void p(mte mteVar, mze mzeVar) {
        mteVar.zzf = mzeVar;
        mteVar.zze = 4;
    }

    public static void q(mte mteVar, k2f k2fVar) {
        mteVar.zzf = k2fVar;
        mteVar.zze = 3;
    }

    public static void r(mte mteVar, int i) {
        mteVar.zzg = i - 1;
        mteVar.zzd |= 1;
    }

    public static use s() {
        return (use) zzb.f();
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
                    return new mbe(zzb);
                }
                return new mte();
            }
            return new cme(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", g2e.c, sxe.class, k2f.class, mze.class, "zzh", g2e.e});
        }
        return (byte) 1;
    }

    public final mze n() {
        if (this.zze == 4) {
            return (mze) this.zzf;
        }
        return mze.o();
    }
}
