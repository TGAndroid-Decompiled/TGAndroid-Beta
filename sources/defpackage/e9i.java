package defpackage;
public final class e9i extends pki {
    private static final e9i zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        e9i e9iVar = new e9i();
        zzb = e9iVar;
        pki.e(e9i.class, e9iVar);
    }

    public static b9i l() {
        return (b9i) zzb.j();
    }

    public static void m(e9i e9iVar, String str) {
        str.getClass();
        e9iVar.zzd |= 1;
        e9iVar.zze = str;
    }

    public static void n(e9i e9iVar, String str) {
        str.getClass();
        e9iVar.zzd |= 2;
        e9iVar.zzf = str;
    }

    @Override
    public final Object h(int i, pki pkiVar) {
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
                    return new oki(zzb);
                }
                return new e9i();
            }
            return new mmi(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
