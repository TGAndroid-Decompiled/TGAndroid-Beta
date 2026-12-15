package defpackage;

import java.util.ArrayList;
public final class jhe extends h3f {
    private static final jhe zzg;
    private static volatile xbf zzh;
    private int zzc;
    private mhe zzd;
    private ohe zze;
    private e5f zzf = ocf.d;

    static {
        jhe jheVar = new jhe();
        zzg = jheVar;
        h3f.g(jhe.class, jheVar);
    }

    public static ihe l() {
        return (ihe) ((d3f) zzg.d(5));
    }

    @Override
    public final Object d(int i) {
        xbf xbfVar;
        switch (gie.a[i - 1]) {
            case 1:
                return new jhe();
            case 2:
                return new d3f(zzg);
            case 3:
                return new mcf(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", che.class});
            case 4:
                return zzg;
            case 5:
                xbf xbfVar2 = zzh;
                if (xbfVar2 == null) {
                    synchronized (jhe.class) {
                        xbf xbfVar3 = zzh;
                        xbfVar = xbfVar3;
                        if (xbfVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
                            xbfVar = obj;
                        }
                    }
                    return xbfVar;
                }
                return xbfVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                bbd.b();
                break;
        }
        return null;
    }

    public final void j(mhe mheVar) {
        this.zzd = mheVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        int i;
        e5f e5fVar = this.zzf;
        if (!e5fVar.zza()) {
            int size = e5fVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzf = e5fVar.zza(i);
        }
        kte.a(arrayList, this.zzf);
    }
}
