package defpackage;
public final class j8i extends vgi {
    private static final j8i zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        j8i j8iVar = new j8i();
        zzb = j8iVar;
        vgi.e(j8i.class, j8iVar);
    }

    public static h8i l() {
        return (h8i) zzb.j();
    }

    public static void m(j8i j8iVar, String str) {
        str.getClass();
        j8iVar.zzd |= 1;
        j8iVar.zze = str;
    }

    @Override
    public final Object h(int i, vgi vgiVar) {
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
                    return new ugi(zzb);
                }
                return new j8i();
            }
            return new sii(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
