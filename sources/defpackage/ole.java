package defpackage;
public final class ole extends gtd {
    private static volatile j3e zzbg;
    private static final ole zzbiv;
    private int zzbb;
    private String zzbis = "";
    private long zzbit;
    private long zzbiu;
    private int zzya;

    static {
        ole oleVar = new ole();
        zzbiv = oleVar;
        gtd.c(ole.class, oleVar);
    }

    public static nle j() {
        return (nle) ((etd) zzbiv.a(5));
    }

    @Override
    public final Object a(int i) {
        j3e j3eVar;
        switch (zle.a[i - 1]) {
            case 1:
                return new ole();
            case 2:
                return new etd(zzbiv);
            case 3:
                return new p4e(zzbiv, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0005\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\u0002\u0003", new Object[]{"zzbb", "zzya", "zzbis", "zzbit", "zzbiu"});
            case 4:
                return zzbiv;
            case 5:
                j3e j3eVar2 = zzbg;
                if (j3eVar2 == null) {
                    synchronized (ole.class) {
                        j3e j3eVar3 = zzbg;
                        j3eVar = j3eVar3;
                        if (j3eVar3 == null) {
                            ?? obj = new Object();
                            zzbg = obj;
                            j3eVar = obj;
                        }
                    }
                    return j3eVar;
                }
                return j3eVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                u5d.b();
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
