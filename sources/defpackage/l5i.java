package defpackage;
public final class l5i extends vgi {
    private static final l5i zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        l5i l5iVar = new l5i();
        zzb = l5iVar;
        vgi.e(l5i.class, l5iVar);
    }

    public static i5i l() {
        return (i5i) zzb.j();
    }

    public static void m(l5i l5iVar, String str) {
        str.getClass();
        l5iVar.zzd |= 1;
        l5iVar.zze = str;
    }

    public static void n(l5i l5iVar, String str) {
        str.getClass();
        l5iVar.zzd |= 2;
        l5iVar.zzf = str;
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
                return new l5i();
            }
            return new sii(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
