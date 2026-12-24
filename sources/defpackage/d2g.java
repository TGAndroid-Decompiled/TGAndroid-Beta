package defpackage;
public final class d2g extends h7g {
    private static final d2g zzb;
    private int zzd;
    private p7g zze;
    private p7g zzf;
    private s2g zzg;

    static {
        d2g d2gVar = new d2g();
        zzb = d2gVar;
        h7g.e(d2g.class, d2gVar);
    }

    public d2g() {
        d9g d9gVar = d9g.d;
        this.zze = d9gVar;
        this.zzf = d9gVar;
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
                return new d2g();
            }
            return new e9g(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003ဉ\u0000", new Object[]{"zzd", "zze", b3g.class, "zzf", pyf.class, "zzg"});
        }
        return (byte) 1;
    }
}
