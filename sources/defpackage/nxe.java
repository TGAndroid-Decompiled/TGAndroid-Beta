package defpackage;
public final class nxe extends p9e {
    private static final nxe zzb;
    private int zzd;
    private tqe zze;
    private long zzf;

    static {
        ?? p9eVar = new p9e();
        zzb = p9eVar;
        p9e.k(nxe.class, p9eVar);
    }

    public static void n(nxe nxeVar, tqe tqeVar) {
        nxeVar.zze = tqeVar;
        nxeVar.zzd |= 1;
    }

    public static void o(nxe nxeVar, long j) {
        nxeVar.zzd |= 2;
        nxeVar.zzf = j;
    }

    public static cxe p() {
        return (cxe) zzb.f();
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
                    return new r7e(zzb);
                }
                return new p9e();
            }
            return new iie(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
