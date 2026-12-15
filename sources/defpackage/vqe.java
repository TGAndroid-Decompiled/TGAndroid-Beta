package defpackage;
public final class vqe extends nyd {
    private static volatile r8e zzbg;
    private static final vqe zzbiv;
    private int zzbb;
    private String zzbis = "";
    private long zzbit;
    private long zzbiu;
    private int zzya;

    static {
        vqe vqeVar = new vqe();
        zzbiv = vqeVar;
        nyd.c(vqe.class, vqeVar);
    }

    public static uqe j() {
        return (uqe) ((lyd) zzbiv.a(5));
    }

    @Override
    public final Object a(int i) {
        r8e r8eVar;
        switch (gre.a[i - 1]) {
            case 1:
                return new vqe();
            case 2:
                return new lyd(zzbiv);
            case 3:
                return new w9e(zzbiv, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0005\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\u0002\u0003", new Object[]{"zzbb", "zzya", "zzbis", "zzbit", "zzbiu"});
            case 4:
                return zzbiv;
            case 5:
                r8e r8eVar2 = zzbg;
                if (r8eVar2 == null) {
                    synchronized (vqe.class) {
                        r8e r8eVar3 = zzbg;
                        r8eVar = r8eVar3;
                        if (r8eVar3 == null) {
                            ?? obj = new Object();
                            zzbg = obj;
                            r8eVar = obj;
                        }
                    }
                    return r8eVar;
                }
                return r8eVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                xad.b();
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
