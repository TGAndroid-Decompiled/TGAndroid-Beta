package defpackage;

import java.util.ArrayList;
public final class p9e extends nve {
    private static final p9e zzg;
    private static volatile d4f zzh;
    private int zzc;
    private s9e zzd;
    private u9e zze;
    private kxe zzf = u4f.d;

    static {
        p9e p9eVar = new p9e();
        zzg = p9eVar;
        nve.g(p9e.class, p9eVar);
    }

    public static o9e l() {
        return (o9e) ((jve) zzg.d(5));
    }

    @Override
    public final Object d(int i) {
        d4f d4fVar;
        switch (mae.a[i - 1]) {
            case 1:
                return new p9e();
            case 2:
                return new jve(zzg);
            case 3:
                return new s4f(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", i9e.class});
            case 4:
                return zzg;
            case 5:
                d4f d4fVar2 = zzh;
                if (d4fVar2 == null) {
                    synchronized (p9e.class) {
                        d4f d4fVar3 = zzh;
                        d4fVar = d4fVar3;
                        if (d4fVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
                            d4fVar = obj;
                        }
                    }
                    return d4fVar;
                }
                return d4fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                w3d.b();
                break;
        }
        return null;
    }

    public final void j(s9e s9eVar) {
        this.zzd = s9eVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        int i;
        kxe kxeVar = this.zzf;
        if (!kxeVar.zza()) {
            int size = kxeVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzf = kxeVar.zza(i);
        }
        qle.a(arrayList, this.zzf);
    }
}
