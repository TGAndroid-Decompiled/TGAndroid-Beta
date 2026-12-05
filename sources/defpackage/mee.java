package defpackage;

import java.util.ArrayList;
public final class mee extends l0f {
    private static final mee zzg;
    private static volatile a9f zzh;
    private int zzc;
    private pee zzd;
    private ree zze;
    private i2f zzf = r9f.d;

    static {
        mee meeVar = new mee();
        zzg = meeVar;
        l0f.g(mee.class, meeVar);
    }

    public static lee l() {
        return (lee) ((h0f) zzg.d(5));
    }

    @Override
    public final Object d(int i) {
        a9f a9fVar;
        switch (jfe.a[i - 1]) {
            case 1:
                return new mee();
            case 2:
                return new h0f(zzg);
            case 3:
                return new p9f(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", fee.class});
            case 4:
                return zzg;
            case 5:
                a9f a9fVar2 = zzh;
                if (a9fVar2 == null) {
                    synchronized (mee.class) {
                        a9f a9fVar3 = zzh;
                        a9fVar = a9fVar3;
                        if (a9fVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
                            a9fVar = obj;
                        }
                    }
                    return a9fVar;
                }
                return a9fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                b8d.b();
                break;
        }
        return null;
    }

    public final void j(pee peeVar) {
        this.zzd = peeVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        int i;
        i2f i2fVar = this.zzf;
        if (!i2fVar.zza()) {
            int size = i2fVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzf = i2fVar.zza(i);
        }
        nqe.a(arrayList, this.zzf);
    }
}
