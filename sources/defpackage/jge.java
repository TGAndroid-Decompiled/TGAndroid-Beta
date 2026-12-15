package defpackage;
public final class jge extends t2f {
    private static final jge zzd;
    private static volatile jbf zze;
    private q4f zzc = acf.d;

    static {
        jge jgeVar = new jge();
        zzd = jgeVar;
        t2f.g(jge.class, jgeVar);
    }

    @Override
    public final Object d(int i) {
        jbf jbfVar;
        switch (she.a[i - 1]) {
            case 1:
                return new jge();
            case 2:
                return new p2f(zzd);
            case 3:
                return new ybf(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", bhe.class});
            case 4:
                return zzd;
            case 5:
                jbf jbfVar2 = zze;
                if (jbfVar2 == null) {
                    synchronized (jge.class) {
                        jbf jbfVar3 = zze;
                        jbfVar = jbfVar3;
                        if (jbfVar3 == null) {
                            ?? obj = new Object();
                            zze = obj;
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
}
