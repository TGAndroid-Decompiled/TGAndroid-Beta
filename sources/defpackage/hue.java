package defpackage;
public final class hue extends b2e {
    private static volatile dce zzbg;
    private static final hue zzbiv;
    private int zzbb;
    private String zzbis = "";
    private long zzbit;
    private long zzbiu;
    private int zzya;

    static {
        hue hueVar = new hue();
        zzbiv = hueVar;
        b2e.c(hue.class, hueVar);
    }

    public static gue j() {
        return (gue) ((z1e) zzbiv.a(5));
    }

    @Override
    public final Object a(int i) {
        dce dceVar;
        switch (sue.a[i - 1]) {
            case 1:
                return new hue();
            case 2:
                return new z1e(zzbiv);
            case 3:
                return new ide(zzbiv, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0005\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\u0002\u0003", new Object[]{"zzbb", "zzya", "zzbis", "zzbit", "zzbiu"});
            case 4:
                return zzbiv;
            case 5:
                dce dceVar2 = zzbg;
                if (dceVar2 == null) {
                    synchronized (hue.class) {
                        dce dceVar3 = zzbg;
                        dceVar = dceVar3;
                        if (dceVar3 == null) {
                            ?? obj = new Object();
                            zzbg = obj;
                            dceVar = obj;
                        }
                    }
                    return dceVar;
                }
                return dceVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                hed.b();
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
