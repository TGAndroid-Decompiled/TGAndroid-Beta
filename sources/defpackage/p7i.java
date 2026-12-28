package defpackage;
public final class p7i extends vgi {
    private static final p7i zzb;
    private int zzd;
    private String zze = "";
    private long zzf;

    static {
        p7i p7iVar = new p7i();
        zzb = p7iVar;
        vgi.e(p7i.class, p7iVar);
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
                return new p7i();
            }
            return new sii(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
