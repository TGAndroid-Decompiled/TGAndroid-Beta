package defpackage;
public final class qdg extends hzg {
    private static final qdg zzf;
    private static volatile x7h zzg;
    private int zzc;
    private int zzd;
    private int zze;

    static {
        ?? hzgVar = new hzg();
        zzf = hzgVar;
        hzg.g(qdg.class, hzgVar);
    }

    @Override
    public final Object d(int i) {
        x7h x7hVar;
        switch (heg.a[i - 1]) {
            case 1:
                return new hzg();
            case 2:
                return new dzg(zzf);
            case 3:
                return new m8h(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                x7h x7hVar2 = zzg;
                if (x7hVar2 == null) {
                    synchronized (qdg.class) {
                        x7h x7hVar3 = zzg;
                        x7hVar = x7hVar3;
                        if (x7hVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
                            x7hVar = obj;
                        }
                    }
                    return x7hVar;
                }
                return x7hVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                yaf.a();
                break;
        }
        return null;
    }
}
