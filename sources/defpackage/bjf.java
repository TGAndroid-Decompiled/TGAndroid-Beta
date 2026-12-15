package defpackage;
public final class bjf extends nuf {
    private static final bjf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        bjf bjfVar = new bjf();
        zzb = bjfVar;
        nuf.e(bjf.class, bjfVar);
    }

    public static yif l() {
        return (yif) zzb.j();
    }

    public static void m(bjf bjfVar, String str) {
        str.getClass();
        bjfVar.zzd |= 1;
        bjfVar.zze = str;
    }

    public static void n(bjf bjfVar, String str) {
        str.getClass();
        bjfVar.zzd |= 2;
        bjfVar.zzf = str;
    }

    @Override
    public final Object h(int i, nuf nufVar) {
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
                    return new muf(zzb);
                }
                return new bjf();
            }
            return new kwf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
