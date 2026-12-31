package defpackage;
public final class ovh extends ofh {
    private static final ovh zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        ovh ovhVar = new ovh();
        zzb = ovhVar;
        ofh.k(ovh.class, ovhVar);
    }

    public static void o(ovh ovhVar, mxh mxhVar) {
        ovhVar.zzh = mxhVar.a;
        ovhVar.zzd |= 2;
    }

    public static void p(ovh ovhVar, o1i o1iVar) {
        ovhVar.zzf = o1iVar;
        ovhVar.zze = 4;
    }

    public static void q(ovh ovhVar, m4i m4iVar) {
        ovhVar.zzf = m4iVar;
        ovhVar.zze = 3;
    }

    public static void r(ovh ovhVar, int i) {
        ovhVar.zzg = i - 1;
        ovhVar.zzd |= 1;
    }

    public static wuh s() {
        return (wuh) zzb.f();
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
                    return new qdh(zzb);
                }
                return new ovh();
            }
            return new eoh(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", k4h.c, uzh.class, m4i.class, o1i.class, "zzh", k4h.e});
        }
        return (byte) 1;
    }

    public final o1i n() {
        if (this.zze == 4) {
            return (o1i) this.zzf;
        }
        return o1i.o();
    }
}
