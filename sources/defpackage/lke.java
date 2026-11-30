package defpackage;
public final class lke extends bsd {
    private static volatile g2e zzbg;
    private static final lke zzbiv;
    private int zzbb;
    private String zzbis = "";
    private long zzbit;
    private long zzbiu;
    private int zzya;

    static {
        lke lkeVar = new lke();
        zzbiv = lkeVar;
        bsd.c(lke.class, lkeVar);
    }

    public static kke j() {
        return (kke) ((zrd) zzbiv.a(5));
    }

    @Override
    public final Object a(int i) {
        g2e g2eVar;
        switch (wke.a[i - 1]) {
            case 1:
                return new lke();
            case 2:
                return new zrd(zzbiv);
            case 3:
                return new l3e(zzbiv, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0005\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\u0002\u0003", new Object[]{"zzbb", "zzya", "zzbis", "zzbit", "zzbiu"});
            case 4:
                return zzbiv;
            case 5:
                g2e g2eVar2 = zzbg;
                if (g2eVar2 == null) {
                    synchronized (lke.class) {
                        g2e g2eVar3 = zzbg;
                        g2eVar = g2eVar3;
                        if (g2eVar3 == null) {
                            ?? obj = new Object();
                            zzbg = obj;
                            g2eVar = obj;
                        }
                    }
                    return g2eVar;
                }
                return g2eVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                p4d.b();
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
