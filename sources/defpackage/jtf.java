package defpackage;
public final class jtf extends v4g {
    private static final jtf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        jtf jtfVar = new jtf();
        zzb = jtfVar;
        v4g.e(jtf.class, jtfVar);
    }

    public static gtf l() {
        return (gtf) zzb.j();
    }

    public static void m(jtf jtfVar, String str) {
        str.getClass();
        jtfVar.zzd |= 1;
        jtfVar.zze = str;
    }

    public static void n(jtf jtfVar, String str) {
        str.getClass();
        jtfVar.zzd |= 2;
        jtfVar.zzf = str;
    }

    @Override
    public final Object h(int i, v4g v4gVar) {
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
                    return new u4g(zzb);
                }
                return new jtf();
            }
            return new s6g(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
