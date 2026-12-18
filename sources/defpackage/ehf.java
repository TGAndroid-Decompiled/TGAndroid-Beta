package defpackage;
public final class ehf extends dse {
    private static final ehf zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        ?? dseVar = new dse();
        zzb = dseVar;
        dse.k(ehf.class, dseVar);
    }

    public static void n(ehf ehfVar, boolean z) {
        ehfVar.zzd |= 8;
        ehfVar.zzh = z;
    }

    public static void o(ehf ehfVar) {
        ehfVar.zzd |= 16;
        ehfVar.zzi = 0;
    }

    public static void p(ehf ehfVar, long j) {
        ehfVar.zzd |= 4;
        ehfVar.zzg = j;
    }

    public static void q(ehf ehfVar) {
        ehfVar.zzd |= 2;
        ehfVar.zzf = true;
    }

    public static wgf r() {
        return (wgf) zzb.f();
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
                    return new fqe(zzb);
                }
                return new dse();
            }
            return new v0f(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
