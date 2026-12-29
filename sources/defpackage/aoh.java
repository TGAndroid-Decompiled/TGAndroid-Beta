package defpackage;
public final class aoh extends a8h {
    private static final aoh zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        aoh aohVar = new aoh();
        zzb = aohVar;
        a8h.k(aoh.class, aohVar);
    }

    public static void o(aoh aohVar, yph yphVar) {
        aohVar.zzh = yphVar.a;
        aohVar.zzd |= 2;
    }

    public static void p(aoh aohVar, auh auhVar) {
        aohVar.zzf = auhVar;
        aohVar.zze = 4;
    }

    public static void q(aoh aohVar, ywh ywhVar) {
        aohVar.zzf = ywhVar;
        aohVar.zze = 3;
    }

    public static void r(aoh aohVar, int i) {
        aohVar.zzg = i - 1;
        aohVar.zzd |= 1;
    }

    public static inh s() {
        return (inh) zzb.f();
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
                return new aoh();
            }
            return new qgh(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", wwg.c, gsh.class, ywh.class, auh.class, "zzh", wwg.e});
        }
        return (byte) 1;
    }

    public final auh n() {
        if (this.zze == 4) {
            return (auh) this.zzf;
        }
        return auh.o();
    }
}
