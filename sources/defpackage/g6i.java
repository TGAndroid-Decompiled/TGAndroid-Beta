package defpackage;
public final class g6i extends vgi {
    private static final g6i zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        ?? vgiVar = new vgi();
        zzb = vgiVar;
        vgi.e(g6i.class, vgiVar);
    }

    public static e6i l() {
        return (e6i) zzb.j();
    }

    public static void m(g6i g6iVar, int i) {
        g6iVar.zzd |= 2;
        g6iVar.zzf = i;
    }

    public static void n(g6i g6iVar, int i) {
        g6iVar.zzd |= 4;
        g6iVar.zzg = i;
    }

    public static void o(g6i g6iVar, int i) {
        g6iVar.zzd |= 8;
        g6iVar.zzh = i;
    }

    public static void p(g6i g6iVar, int i) {
        g6iVar.zzd |= 16;
        g6iVar.zzi = i;
    }

    public static void q(g6i g6iVar, int i) {
        g6iVar.zze = i - 1;
        g6iVar.zzd |= 1;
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
            return new sii(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", dm5.x, "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
