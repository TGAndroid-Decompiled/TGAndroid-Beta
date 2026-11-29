package defpackage;
public final class dze extends dae {
    private static final dze zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        ?? daeVar = new dae();
        zzb = daeVar;
        dae.k(dze.class, daeVar);
    }

    public static void n(dze dzeVar, boolean z) {
        dzeVar.zzd |= 8;
        dzeVar.zzh = z;
    }

    public static void o(dze dzeVar) {
        dzeVar.zzd |= 16;
        dzeVar.zzi = 0;
    }

    public static void p(dze dzeVar, long j) {
        dzeVar.zzd |= 4;
        dzeVar.zzg = j;
    }

    public static void q(dze dzeVar) {
        dzeVar.zzd |= 2;
        dzeVar.zzf = true;
    }

    public static vye r() {
        return (vye) zzb.f();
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
                    return new f8e(zzb);
                }
                return new dae();
            }
            return new vie(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
