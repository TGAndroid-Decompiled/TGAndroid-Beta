package defpackage;
public final class odf extends zof {
    private static final odf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        odf odfVar = new odf();
        zzb = odfVar;
        zof.e(odf.class, odfVar);
    }

    public static ldf l() {
        return (ldf) zzb.j();
    }

    public static void m(odf odfVar, String str) {
        str.getClass();
        odfVar.zzd |= 1;
        odfVar.zze = str;
    }

    public static void n(odf odfVar, String str) {
        str.getClass();
        odfVar.zzd |= 2;
        odfVar.zzf = str;
    }

    @Override
    public final Object h(int i, zof zofVar) {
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
                    return new yof(zzb);
                }
                return new odf();
            }
            return new wqf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
