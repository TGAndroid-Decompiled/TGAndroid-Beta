package defpackage;
public final class vnf extends puf {
    private static final vnf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        vnf vnfVar = new vnf();
        zzb = vnfVar;
        puf.e(vnf.class, vnfVar);
    }

    @Override
    public final Object h(int i, puf pufVar) {
        int i2 = i - 1;
        if (i2 != 0) {
            byte b = 1;
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            if (pufVar == null) {
                                b = 0;
                            }
                            this.zzh = b;
                            return null;
                        }
                        return zzb;
                    }
                    return new ouf(zzb);
                }
                return new vnf();
            }
            return new mwf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", cm5.s, "zzf", "zzg", wuf.F});
        }
        return Byte.valueOf(this.zzh);
    }
}
