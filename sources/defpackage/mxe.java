package defpackage;
public final class mxe extends jbe {
    private static final mxe zzb;
    private int zzd;
    private hce zze = vje.e;
    private String zzf = "";
    private boolean zzg;

    static {
        mxe mxeVar = new mxe();
        zzb = mxeVar;
        jbe.k(mxe.class, mxeVar);
    }

    public static void n(mxe mxeVar, boolean z) {
        mxeVar.zzd |= 2;
        mxeVar.zzg = z;
    }

    public static mxe o() {
        return zzb;
    }

    @Override
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 == 5) {
                            return zzb;
                        }
                        throw null;
                    }
                    return new l9e(zzb);
                }
                return new mxe();
            }
            return new bke(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", cxe.class, "zzf", "zzg"});
        }
        return (byte) 1;
    }
}
