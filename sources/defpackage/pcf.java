package defpackage;
public final class pcf extends aof {
    private static final pcf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        pcf pcfVar = new pcf();
        zzb = pcfVar;
        aof.e(pcf.class, pcfVar);
    }

    public static mcf l() {
        return (mcf) zzb.j();
    }

    public static void m(pcf pcfVar, String str) {
        str.getClass();
        pcfVar.zzd |= 1;
        pcfVar.zze = str;
    }

    public static void n(pcf pcfVar, String str) {
        str.getClass();
        pcfVar.zzd |= 2;
        pcfVar.zzf = str;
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
                return new pcf();
            }
            return new xpf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
