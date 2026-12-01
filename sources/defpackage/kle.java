package defpackage;
public final class kle extends ctd {
    private static volatile f3e zzbg;
    private static final kle zzbiv;
    private int zzbb;
    private String zzbis = "";
    private long zzbit;
    private long zzbiu;
    private int zzya;

    static {
        kle kleVar = new kle();
        zzbiv = kleVar;
        ctd.c(kle.class, kleVar);
    }

    public static jle j() {
        return (jle) ((atd) zzbiv.a(5));
    }

    @Override
    public final Object a(int i) {
        f3e f3eVar;
        switch (vle.a[i - 1]) {
            case 1:
                return new kle();
            case 2:
                return new atd(zzbiv);
            case 3:
                return new l4e(zzbiv, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0005\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\u0002\u0003", new Object[]{"zzbb", "zzya", "zzbis", "zzbit", "zzbiu"});
            case 4:
                return zzbiv;
            case 5:
                f3e f3eVar2 = zzbg;
                if (f3eVar2 == null) {
                    synchronized (kle.class) {
                        f3e f3eVar3 = zzbg;
                        f3eVar = f3eVar3;
                        if (f3eVar3 == null) {
                            ?? obj = new Object();
                            zzbg = obj;
                            f3eVar = obj;
                        }
                    }
                    return f3eVar;
                }
                return f3eVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                p5d.b();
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
