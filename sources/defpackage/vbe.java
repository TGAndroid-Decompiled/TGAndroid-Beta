package defpackage;
public final class vbe extends xxe {
    private static final vbe zzj;
    private static volatile m6f zzk;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private float zzi;

    static {
        ?? xxeVar = new xxe();
        zzj = xxeVar;
        xxe.g(vbe.class, xxeVar);
    }

    @Override
    public final Object d(int i) {
        m6f m6fVar;
        switch (vce.a[i - 1]) {
            case 1:
                return new xxe();
            case 2:
                return new txe(zzj);
            case 3:
                return new b7f(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", lde.f, "zze", lde.e, "zzf", lde.d, "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                m6f m6fVar2 = zzk;
                if (m6fVar2 == null) {
                    synchronized (vbe.class) {
                        m6f m6fVar3 = zzk;
                        m6fVar = m6fVar3;
                        if (m6fVar3 == null) {
                            ?? obj = new Object();
                            zzk = obj;
                            m6fVar = obj;
                        }
                    }
                    return m6fVar;
                }
                return m6fVar2;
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
}
