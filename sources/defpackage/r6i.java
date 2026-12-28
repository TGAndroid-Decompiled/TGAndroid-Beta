package defpackage;
public final class r6i extends vgi {
    private static final r6i zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        ?? vgiVar = new vgi();
        zzb = vgiVar;
        vgi.e(r6i.class, vgiVar);
    }

    public static p6i l() {
        return (p6i) zzb.j();
    }

    public static void m(r6i r6iVar, int i) {
        r6iVar.zzd |= 2;
        r6iVar.zzf = i;
    }

    public static void n(r6i r6iVar, int i) {
        r6iVar.zzd |= 4;
        r6iVar.zzg = i;
    }

    public static void o(r6i r6iVar, int i) {
        r6iVar.zzd |= 8;
        r6iVar.zzh = i;
    }

    public static void p(r6i r6iVar, int i) {
        r6iVar.zze = i - 1;
        r6iVar.zzd |= 1;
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
                return new vgi();
            }
            return new sii(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", g8h.w, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
