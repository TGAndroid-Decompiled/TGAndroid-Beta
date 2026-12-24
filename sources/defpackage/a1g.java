package defpackage;
public final class a1g extends h7g {
    private static final a1g zzb;
    private int zzd;
    private long zze;
    private n7g zzf;
    private n7g zzg;

    static {
        a1g a1gVar = new a1g();
        zzb = a1gVar;
        h7g.e(a1g.class, a1gVar);
    }

    public a1g() {
        l8g l8gVar = l8g.d;
        this.zzf = l8gVar;
        this.zzg = l8gVar;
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
                return new a1g();
            }
            return new e9g(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001စ\u0000\u0002\u0017\u0003\u0017", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        return (byte) 1;
    }
}
