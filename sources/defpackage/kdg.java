package defpackage;

import java.util.ArrayList;
public final class kdg extends hzg {
    private static final kdg zzg;
    private static volatile x7h zzh;
    private int zzc;
    private ndg zzd;
    private pdg zze;
    private e1h zzf = o8h.d;

    static {
        kdg kdgVar = new kdg();
        zzg = kdgVar;
        hzg.g(kdg.class, kdgVar);
    }

    public static jdg l() {
        return (jdg) ((dzg) zzg.d(5));
    }

    @Override
    public final Object d(int i) {
        x7h x7hVar;
        switch (heg.a[i - 1]) {
            case 1:
                return new kdg();
            case 2:
                return new dzg(zzg);
            case 3:
                return new m8h(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", ddg.class});
            case 4:
                return zzg;
            case 5:
                x7h x7hVar2 = zzh;
                if (x7hVar2 == null) {
                    synchronized (kdg.class) {
                        x7h x7hVar3 = zzh;
                        x7hVar = x7hVar3;
                        if (x7hVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
                            x7hVar = obj;
                        }
                    }
                    return x7hVar;
                }
                return x7hVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                yaf.a();
                break;
        }
        return null;
    }

    public final void j(ndg ndgVar) {
        this.zzd = ndgVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        int i;
        e1h e1hVar = this.zzf;
        if (!e1hVar.zza()) {
            int size = e1hVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzf = e1hVar.zza(i);
        }
        kpg.a(arrayList, this.zzf);
    }
}
