package defpackage;
public final class t3f extends mbe {
    private static volatile rle zzbg;
    private static final t3f zzbiv;
    private int zzbb;
    private String zzbis = "";
    private long zzbit;
    private long zzbiu;
    private int zzya;

    static {
        t3f t3fVar = new t3f();
        zzbiv = t3fVar;
        mbe.c(t3f.class, t3fVar);
    }

    public static s3f j() {
        return (s3f) ((kbe) zzbiv.a(5));
    }

    @Override
    public final Object a(int i) {
        rle rleVar;
        switch (e4f.a[i - 1]) {
            case 1:
                return new t3f();
            case 2:
                return new kbe(zzbiv);
            case 3:
                return new vme(zzbiv, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0005\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\u0002\u0003", new Object[]{"zzbb", "zzya", "zzbis", "zzbit", "zzbiu"});
            case 4:
                return zzbiv;
            case 5:
                rle rleVar2 = zzbg;
                if (rleVar2 == null) {
                    synchronized (t3f.class) {
                        rle rleVar3 = zzbg;
                        rleVar = rleVar3;
                        if (rleVar3 == null) {
                            ?? obj = new Object();
                            zzbg = obj;
                            rleVar = obj;
                        }
                    }
                    return rleVar;
                }
                return rleVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                uod.b();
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
