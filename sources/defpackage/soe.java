package defpackage;
public final class soe extends lwd {
    private static volatile p6e zzbg;
    private static final soe zzbiv;
    private int zzbb;
    private String zzbis = "";
    private long zzbit;
    private long zzbiu;
    private int zzya;

    static {
        soe soeVar = new soe();
        zzbiv = soeVar;
        lwd.c(soe.class, soeVar);
    }

    public static roe j() {
        return (roe) ((jwd) zzbiv.a(5));
    }

    @Override
    public final Object a(int i) {
        p6e p6eVar;
        switch (dpe.a[i - 1]) {
            case 1:
                return new soe();
            case 2:
                return new jwd(zzbiv);
            case 3:
                return new u7e(zzbiv, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0005\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\u0002\u0003", new Object[]{"zzbb", "zzya", "zzbis", "zzbit", "zzbiu"});
            case 4:
                return zzbiv;
            case 5:
                p6e p6eVar2 = zzbg;
                if (p6eVar2 == null) {
                    synchronized (soe.class) {
                        p6e p6eVar3 = zzbg;
                        p6eVar = p6eVar3;
                        if (p6eVar3 == null) {
                            ?? obj = new Object();
                            zzbg = obj;
                            p6eVar = obj;
                        }
                    }
                    return p6eVar;
                }
                return p6eVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                t8d.b();
                break;
        }
        return null;
    }

    public final int e() {
        return this.zzya;
    }

    public final boolean f() {
        if ((this.zzbb & 1) == 1) {
            return true;
        }
        return false;
    }

    public final String g() {
        return this.zzbis;
    }

    public final long h() {
        return this.zzbit;
    }

    public final long i() {
        return this.zzbiu;
    }

    public final void k(String str) {
        this.zzbb |= 2;
        this.zzbis = str;
    }

    public final void l(long j) {
        this.zzbb |= 4;
        this.zzbit = j;
    }

    public final void m(long j) {
        this.zzbb |= 8;
        this.zzbiu = j;
    }
}
