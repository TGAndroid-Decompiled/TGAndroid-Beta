package defpackage;
public final class lxe extends jhe {
    private static final lxe zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        lxe lxeVar = new lxe();
        zzb = lxeVar;
        jhe.k(lxe.class, lxeVar);
    }

    public static void o(lxe lxeVar, jze jzeVar) {
        lxeVar.zzh = jzeVar.a;
        lxeVar.zzd |= 2;
    }

    public static void p(lxe lxeVar, l3f l3fVar) {
        lxeVar.zzf = l3fVar;
        lxeVar.zze = 4;
    }

    public static void q(lxe lxeVar, j6f j6fVar) {
        lxeVar.zzf = j6fVar;
        lxeVar.zze = 3;
    }

    public static void r(lxe lxeVar, int i) {
        lxeVar.zzg = i - 1;
        lxeVar.zzd |= 1;
    }

    public static twe s() {
        return (twe) zzb.f();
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
                    return new lfe(zzb);
                }
                return new lxe();
            }
            return new bqe(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", f6e.c, r1f.class, j6f.class, l3f.class, "zzh", f6e.e});
        }
        return (byte) 1;
    }

    public final l3f n() {
        if (this.zze == 4) {
            return (l3f) this.zzf;
        }
        return l3f.o();
    }
}
