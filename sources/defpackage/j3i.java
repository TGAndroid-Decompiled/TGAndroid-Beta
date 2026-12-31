package defpackage;
public final class j3i extends ofh {
    private static final j3i zzb;
    private int zzd;
    private owh zze;
    private long zzf;

    static {
        ?? ofhVar = new ofh();
        zzb = ofhVar;
        ofh.k(j3i.class, ofhVar);
    }

    public static void n(j3i j3iVar, owh owhVar) {
        j3iVar.zze = owhVar;
        j3iVar.zzd |= 1;
    }

    public static void o(j3i j3iVar, long j) {
        j3iVar.zzd |= 2;
        j3iVar.zzf = j;
    }

    public static y2i p() {
        return (y2i) zzb.f();
    }

    @Override
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 == 5) {
                            return zzb;
                        }
                        throw null;
                    }
                    return new qdh(zzb);
                }
                return new ofh();
            }
            return new eoh(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
