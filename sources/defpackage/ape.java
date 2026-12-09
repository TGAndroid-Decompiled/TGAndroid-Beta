package defpackage;
public final class ape extends swd {
    private static volatile w6e zzbg;
    private static final ape zzbiv;
    private int zzbb;
    private String zzbis = "";
    private long zzbit;
    private long zzbiu;
    private int zzya;

    static {
        ape apeVar = new ape();
        zzbiv = apeVar;
        swd.c(ape.class, apeVar);
    }

    public static zoe j() {
        return (zoe) ((qwd) zzbiv.a(5));
    }

    @Override
    public final Object a(int i) {
        w6e w6eVar;
        switch (lpe.a[i - 1]) {
            case 1:
                return new ape();
            case 2:
                return new qwd(zzbiv);
            case 3:
                return new b8e(zzbiv, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0005\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\u0002\u0003", new Object[]{"zzbb", "zzya", "zzbis", "zzbit", "zzbiu"});
            case 4:
                return zzbiv;
            case 5:
                w6e w6eVar2 = zzbg;
                if (w6eVar2 == null) {
                    synchronized (ape.class) {
                        w6e w6eVar3 = zzbg;
                        w6eVar = w6eVar3;
                        if (w6eVar3 == null) {
                            ?? obj = new Object();
                            zzbg = obj;
                            w6eVar = obj;
                        }
                    }
                    return w6eVar;
                }
                return w6eVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                c9d.b();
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
