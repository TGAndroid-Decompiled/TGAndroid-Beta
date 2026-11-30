package defpackage;
public final class aef extends aof {
    private static final aef zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        ?? aofVar = new aof();
        zzb = aofVar;
        aof.e(aef.class, aofVar);
    }

    public static ydf l() {
        return (ydf) zzb.j();
    }

    public static void m(aef aefVar, int i) {
        aefVar.zzd |= 2;
        aefVar.zzf = i;
    }

    public static void n(aef aefVar, int i) {
        aefVar.zze = i - 1;
        aefVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, aof aofVar) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            return null;
                        }
                        return zzb;
                    }
                    return new znf(zzb);
                }
                return new aof();
            }
            return new xpf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", uef.y, "zzf"});
        }
        return (byte) 1;
    }
}
