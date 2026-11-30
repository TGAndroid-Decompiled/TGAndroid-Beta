package defpackage;
public final class nff extends aof {
    private static final nff zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        nff nffVar = new nff();
        zzb = nffVar;
        aof.e(nff.class, nffVar);
    }

    public static lff l() {
        return (lff) zzb.j();
    }

    public static void m(nff nffVar, String str) {
        str.getClass();
        nffVar.zzd |= 1;
        nffVar.zze = str;
    }

    @Override
    public final Object h(int i, aof aofVar) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            return null;
                        }
                        return zzb;
                    }
                    return new znf(zzb);
                }
                return new nff();
            }
            return new xpf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
