package defpackage;
public final class mgf extends zof {
    private static final mgf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        mgf mgfVar = new mgf();
        zzb = mgfVar;
        zof.e(mgf.class, mgfVar);
    }

    public static kgf l() {
        return (kgf) zzb.j();
    }

    public static void m(mgf mgfVar, String str) {
        str.getClass();
        mgfVar.zzd |= 1;
        mgfVar.zze = str;
    }

    @Override
    public final Object h(int i, zof zofVar) {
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
                    return new yof(zzb);
                }
                return new mgf();
            }
            return new wqf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
