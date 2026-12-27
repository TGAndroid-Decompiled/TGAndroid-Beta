package defpackage;
public final class aih extends oqh {
    private static final aih zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        aih aihVar = new aih();
        zzb = aihVar;
        oqh.e(aih.class, aihVar);
    }

    public static zhh l() {
        return (zhh) zzb.j();
    }

    public static void m(aih aihVar, String str) {
        str.getClass();
        aihVar.zzd |= 1;
        aihVar.zze = str;
    }

    @Override
    public final Object h(int i, oqh oqhVar) {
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
                    return new nqh(zzb);
                }
                return new aih();
            }
            return new lsh(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
