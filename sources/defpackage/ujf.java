package defpackage;
public final class ujf extends luf {
    private static final ujf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        ?? lufVar = new luf();
        zzb = lufVar;
        luf.e(ujf.class, lufVar);
    }

    public static sjf l() {
        return (sjf) zzb.j();
    }

    public static void m(ujf ujfVar, int i) {
        ujfVar.zzd |= 2;
        ujfVar.zzf = i;
    }

    public static void n(ujf ujfVar, int i) {
        ujfVar.zzd |= 4;
        ujfVar.zzg = i;
    }

    public static void o(ujf ujfVar, int i) {
        ujfVar.zzd |= 8;
        ujfVar.zzh = i;
    }

    public static void p(ujf ujfVar, int i) {
        ujfVar.zzd |= 16;
        ujfVar.zzi = i;
    }

    public static void q(ujf ujfVar, int i) {
        ujfVar.zze = i - 1;
        ujfVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, luf lufVar) {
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
                    return new kuf(zzb);
                }
                return new luf();
            }
            return new iwf(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", suf.y, "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
