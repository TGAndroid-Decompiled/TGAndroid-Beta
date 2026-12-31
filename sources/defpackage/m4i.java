package defpackage;
public final class m4i extends ofh {
    private static final m4i zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        ?? ofhVar = new ofh();
        zzb = ofhVar;
        ofh.k(m4i.class, ofhVar);
    }

    public static void n(m4i m4iVar, boolean z) {
        m4iVar.zzd |= 8;
        m4iVar.zzh = z;
    }

    public static void o(m4i m4iVar) {
        m4iVar.zzd |= 16;
        m4iVar.zzi = 0;
    }

    public static void p(m4i m4iVar, long j) {
        m4iVar.zzd |= 4;
        m4iVar.zzg = j;
    }

    public static void q(m4i m4iVar) {
        m4iVar.zzd |= 2;
        m4iVar.zzf = true;
    }

    public static e4i r() {
        return (e4i) zzb.f();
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
                return new ofh();
            }
            return new eoh(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
