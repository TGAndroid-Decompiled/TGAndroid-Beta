package defpackage;
public final class ree extends a1f {
    private static final ree zzd;
    private static volatile q9f zze;
    private x2f zzc = haf.d;

    static {
        ree reeVar = new ree();
        zzd = reeVar;
        a1f.g(ree.class, reeVar);
    }

    @Override
    public final Object d(int i) {
        q9f q9fVar;
        switch (age.a[i - 1]) {
            case 1:
                return new ree();
            case 2:
                return new w0f(zzd);
            case 3:
                return new faf(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", jfe.class});
            case 4:
                return zzd;
            case 5:
                q9f q9fVar2 = zze;
                if (q9fVar2 == null) {
                    synchronized (ree.class) {
                        q9f q9fVar3 = zze;
                        q9fVar = q9fVar3;
                        if (q9fVar3 == null) {
                            ?? obj = new Object();
                            zze = obj;
                            q9fVar = obj;
                        }
                    }
                    return q9fVar;
                }
                return q9fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                t8d.b();
                break;
        }
        return null;
    }
}
