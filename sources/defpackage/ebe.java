package defpackage;
public final class ebe extends txe {
    private static final ebe zzf;
    private static volatile i6f zzg;
    private int zzc;
    private String zzd = "";
    private String zze = "";

    static {
        ebe ebeVar = new ebe();
        zzf = ebeVar;
        txe.g(ebe.class, ebeVar);
    }

    public static dbe k() {
        return (dbe) ((pxe) zzf.d(5));
    }

    @Override
    public final Object d(int i) {
        i6f i6fVar;
        switch (rce.a[i - 1]) {
            case 1:
                return new ebe();
            case 2:
                return new pxe(zzf);
            case 3:
                return new x6f(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                i6f i6fVar2 = zzg;
                if (i6fVar2 == null) {
                    synchronized (ebe.class) {
                        i6f i6fVar3 = zzg;
                        i6fVar = i6fVar3;
                        if (i6fVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
                            i6fVar = obj;
                        }
                    }
                    return i6fVar;
                }
                return i6fVar2;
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

    public final void j(String str) {
        str.getClass();
        this.zzc |= 1;
        this.zzd = str;
    }

    public final void m(String str) {
        this.zzc |= 2;
        this.zze = str;
    }
}
