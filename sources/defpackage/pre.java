package defpackage;

import java.util.ArrayList;
public final class pre extends odf {
    private static final pre zzg;
    private static volatile dmf zzh;
    private int zzc;
    private sre zzd;
    private ure zze;
    private lff zzf = umf.d;

    static {
        pre preVar = new pre();
        zzg = preVar;
        odf.g(pre.class, preVar);
    }

    public static ore l() {
        return (ore) ((kdf) zzg.d(5));
    }

    @Override
    public final Object d(int i) {
        dmf dmfVar;
        switch (mse.a[i - 1]) {
            case 1:
                return new pre();
            case 2:
                return new kdf(zzg);
            case 3:
                return new smf(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", ire.class});
            case 4:
                return zzg;
            case 5:
                dmf dmfVar2 = zzh;
                if (dmfVar2 == null) {
                    synchronized (pre.class) {
                        dmf dmfVar3 = zzh;
                        dmfVar = dmfVar3;
                        if (dmfVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
                            dmfVar = obj;
                        }
                    }
                    return dmfVar;
                }
                return dmfVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                hpd.a();
                break;
        }
        return null;
    }

    public final void j(sre sreVar) {
        this.zzd = sreVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        int i;
        lff lffVar = this.zzf;
        if (!lffVar.zza()) {
            int size = lffVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzf = lffVar.zza(i);
        }
        r3f.a(arrayList, this.zzf);
    }
}
