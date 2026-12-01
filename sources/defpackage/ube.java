package defpackage;

import java.util.ArrayList;
public final class ube extends txe {
    private static final ube zzg;
    private static volatile i6f zzh;
    private int zzc;
    private xbe zzd;
    private zbe zze;
    private qze zzf = z6f.d;

    static {
        ube ubeVar = new ube();
        zzg = ubeVar;
        txe.g(ube.class, ubeVar);
    }

    public static tbe l() {
        return (tbe) ((pxe) zzg.d(5));
    }

    @Override
    public final Object d(int i) {
        i6f i6fVar;
        switch (rce.a[i - 1]) {
            case 1:
                return new ube();
            case 2:
                return new pxe(zzg);
            case 3:
                return new x6f(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", nbe.class});
            case 4:
                return zzg;
            case 5:
                i6f i6fVar2 = zzh;
                if (i6fVar2 == null) {
                    synchronized (ube.class) {
                        i6f i6fVar3 = zzh;
                        i6fVar = i6fVar3;
                        if (i6fVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
                            i6fVar = obj;
                        }
                    }
                    return i6fVar;
                }
                return i6fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                p5d.b();
                break;
        }
        return null;
    }

    public final void j(xbe xbeVar) {
        this.zzd = xbeVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        int i;
        qze qzeVar = this.zzf;
        if (!qzeVar.zza()) {
            int size = qzeVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzf = qzeVar.zza(i);
        }
        vne.a(arrayList, this.zzf);
    }
}
