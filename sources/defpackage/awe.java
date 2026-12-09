package defpackage;
public final class awe extends yfe {
    private static final awe zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        awe aweVar = new awe();
        zzb = aweVar;
        yfe.k(awe.class, aweVar);
    }

    public static void o(awe aweVar, yxe yxeVar) {
        aweVar.zzh = yxeVar.a;
        aweVar.zzd |= 2;
    }

    public static void p(awe aweVar, b2f b2fVar) {
        aweVar.zzf = b2fVar;
        aweVar.zze = 4;
    }

    public static void q(awe aweVar, z4f z4fVar) {
        aweVar.zzf = z4fVar;
        aweVar.zze = 3;
    }

    public static void r(awe aweVar, int i) {
        aweVar.zzg = i - 1;
        aweVar.zzd |= 1;
    }

    public static ive s() {
        return (ive) zzb.f();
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
                    return new aee(zzb);
                }
                return new awe();
            }
            return new qoe(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", u4e.c, h0f.class, z4f.class, b2f.class, "zzh", u4e.e});
        }
        return (byte) 1;
    }

    public final b2f n() {
        if (this.zze == 4) {
            return (b2f) this.zzf;
        }
        return b2f.o();
    }
}
