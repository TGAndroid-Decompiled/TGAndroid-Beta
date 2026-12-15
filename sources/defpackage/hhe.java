package defpackage;

import java.util.ArrayList;
public final class hhe extends f3f {
    private static final hhe zzg;
    private static volatile vbf zzh;
    private int zzc;
    private khe zzd;
    private mhe zze;
    private c5f zzf = mcf.d;

    static {
        hhe hheVar = new hhe();
        zzg = hheVar;
        f3f.g(hhe.class, hheVar);
    }

    public static ghe l() {
        return (ghe) ((b3f) zzg.d(5));
    }

    @Override
    public final Object d(int i) {
        vbf vbfVar;
        switch (eie.a[i - 1]) {
            case 1:
                return new hhe();
            case 2:
                return new b3f(zzg);
            case 3:
                return new kcf(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", ahe.class});
            case 4:
                return zzg;
            case 5:
                vbf vbfVar2 = zzh;
                if (vbfVar2 == null) {
                    synchronized (hhe.class) {
                        vbf vbfVar3 = zzh;
                        vbfVar = vbfVar3;
                        if (vbfVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
                            vbfVar = obj;
                        }
                    }
                    return vbfVar;
                }
                return vbfVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                zad.b();
                break;
        }
        return null;
    }

    public final void j(khe kheVar) {
        this.zzd = kheVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        int i;
        c5f c5fVar = this.zzf;
        if (!c5fVar.zza()) {
            int size = c5fVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzf = c5fVar.zza(i);
        }
        ite.a(arrayList, this.zzf);
    }
}
