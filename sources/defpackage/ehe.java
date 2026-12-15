package defpackage;
public final class ehe extends t2f {
    private static final ehe zzi;
    private static volatile jbf zzj;
    private int zzc;
    private lge zzd;
    private zge zze;
    private vge zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? t2fVar = new t2f();
        zzi = t2fVar;
        t2f.g(ehe.class, t2fVar);
    }

    public static dhe k() {
        return (dhe) ((p2f) zzi.d(5));
    }

    @Override
    public final Object d(int i) {
        jbf jbfVar;
        switch (she.a[i - 1]) {
            case 1:
                return new t2f();
            case 2:
                return new p2f(zzi);
            case 3:
                return new ybf(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                jbf jbfVar2 = zzj;
                if (jbfVar2 == null) {
                    synchronized (ehe.class) {
                        jbf jbfVar3 = zzj;
                        jbfVar = jbfVar3;
                        if (jbfVar3 == null) {
                            ?? obj = new Object();
                            zzj = obj;
                            jbfVar = obj;
                        }
                    }
                    return jbfVar;
                }
                return jbfVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                oad.b();
                break;
        }
        return null;
    }

    public final void j(vge vgeVar) {
        this.zzf = vgeVar;
        this.zzc |= 4;
    }
}
