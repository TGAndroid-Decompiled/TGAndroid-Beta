package defpackage;
public final class nle extends ftd {
    private static volatile i3e zzbg;
    private static final nle zzbiv;
    private int zzbb;
    private String zzbis = "";
    private long zzbit;
    private long zzbiu;
    private int zzya;

    static {
        nle nleVar = new nle();
        zzbiv = nleVar;
        ftd.c(nle.class, nleVar);
    }

    public static mle j() {
        return (mle) ((dtd) zzbiv.a(5));
    }

    @Override
    public final Object a(int i) {
        i3e i3eVar;
        switch (yle.a[i - 1]) {
            case 1:
                return new nle();
            case 2:
                return new dtd(zzbiv);
            case 3:
                return new o4e(zzbiv, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0005\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\u0002\u0003", new Object[]{"zzbb", "zzya", "zzbis", "zzbit", "zzbiu"});
            case 4:
                return zzbiv;
            case 5:
                i3e i3eVar2 = zzbg;
                if (i3eVar2 == null) {
                    synchronized (nle.class) {
                        i3e i3eVar3 = zzbg;
                        i3eVar = i3eVar3;
                        if (i3eVar3 == null) {
                            ?? obj = new Object();
                            zzbg = obj;
                            i3eVar = obj;
                        }
                    }
                    return i3eVar;
                }
                return i3eVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                s5d.b();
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
