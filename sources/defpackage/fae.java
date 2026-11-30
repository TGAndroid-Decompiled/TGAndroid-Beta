package defpackage;
public final class fae extends uwe {
    private static final fae zzf;
    private static volatile j5f zzg;
    private int zzc;
    private String zzd = "";
    private String zze = "";

    static {
        fae faeVar = new fae();
        zzf = faeVar;
        uwe.g(fae.class, faeVar);
    }

    public static eae k() {
        return (eae) ((qwe) zzf.d(5));
    }

    @Override
    public final Object d(int i) {
        j5f j5fVar;
        switch (sbe.a[i - 1]) {
            case 1:
                return new fae();
            case 2:
                return new qwe(zzf);
            case 3:
                return new y5f(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                j5f j5fVar2 = zzg;
                if (j5fVar2 == null) {
                    synchronized (fae.class) {
                        j5f j5fVar3 = zzg;
                        j5fVar = j5fVar3;
                        if (j5fVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
                            j5fVar = obj;
                        }
                    }
                    return j5fVar;
                }
                return j5fVar2;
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
