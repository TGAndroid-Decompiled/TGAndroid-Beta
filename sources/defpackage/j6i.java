package defpackage;
public final class j6i extends vgi {
    private static final j6i zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? vgiVar = new vgi();
        zzb = vgiVar;
        vgi.e(j6i.class, vgiVar);
    }

    public static i6i l() {
        return (i6i) zzb.j();
    }

    public static void m(j6i j6iVar, int i) {
        j6iVar.zzd |= 2;
        j6iVar.zzf = i;
    }

    public static void n(j6i j6iVar, int i) {
        j6iVar.zzd |= 4;
        j6iVar.zzg = i;
    }

    public static void o(j6i j6iVar, boolean z) {
        j6iVar.zzd |= 8;
        j6iVar.zzh = z;
    }

    public static void p(j6i j6iVar, int i) {
        j6iVar.zze = i - 1;
        j6iVar.zzd |= 1;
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
            return new sii(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", gn7.w, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
