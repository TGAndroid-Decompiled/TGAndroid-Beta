package defpackage;
public final class qhf extends dqf {
    private static final qhf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        qhf qhfVar = new qhf();
        zzb = qhfVar;
        dqf.e(qhf.class, qhfVar);
    }

    public static ohf l() {
        return (ohf) zzb.j();
    }

    public static void m(qhf qhfVar, String str) {
        str.getClass();
        qhfVar.zzd |= 1;
        qhfVar.zze = str;
    }

    @Override
    public final Object h(int i, dqf dqfVar) {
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
                    return new cqf(zzb);
                }
                return new qhf();
            }
            return new asf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
