package defpackage;
public final class pji extends asi {
    private static final pji zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        pji pjiVar = new pji();
        zzb = pjiVar;
        asi.e(pji.class, pjiVar);
    }

    public static nji l() {
        return (nji) zzb.j();
    }

    public static void m(pji pjiVar, String str) {
        str.getClass();
        pjiVar.zzd |= 1;
        pjiVar.zze = str;
    }

    @Override
    public final Object h(int i, asi asiVar) {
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
                    return new zri(zzb);
                }
                return new pji();
            }
            return new xti(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
