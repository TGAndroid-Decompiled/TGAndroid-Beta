package defpackage;
public final class rwf extends h7g {
    private static final rwf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        ?? h7gVar = new h7g();
        zzb = h7gVar;
        h7g.e(rwf.class, h7gVar);
    }

    public static pwf l() {
        return (pwf) zzb.j();
    }

    public static void m(rwf rwfVar, int i) {
        rwfVar.zzd |= 2;
        rwfVar.zzf = i;
    }

    public static void n(rwf rwfVar, int i) {
        rwfVar.zzd |= 4;
        rwfVar.zzg = i;
    }

    public static void o(rwf rwfVar, int i) {
        rwfVar.zzd |= 8;
        rwfVar.zzh = i;
    }

    public static void p(rwf rwfVar, int i) {
        rwfVar.zzd |= 16;
        rwfVar.zzi = i;
    }

    public static void q(rwf rwfVar, int i) {
        rwfVar.zze = i - 1;
        rwfVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, h7g h7gVar) {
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
                    return new g7g(zzb);
                }
                return new h7g();
            }
            return new e9g(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", bs5.w, "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
