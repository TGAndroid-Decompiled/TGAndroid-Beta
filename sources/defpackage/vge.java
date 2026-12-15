package defpackage;

import java.util.ArrayList;
public final class vge extends t2f {
    private static final vge zzg;
    private static volatile jbf zzh;
    private int zzc;
    private yge zzd;
    private ahe zze;
    private q4f zzf = acf.d;

    static {
        vge vgeVar = new vge();
        zzg = vgeVar;
        t2f.g(vge.class, vgeVar);
    }

    public static uge l() {
        return (uge) ((p2f) zzg.d(5));
    }

    @Override
    public final Object d(int i) {
        jbf jbfVar;
        switch (she.a[i - 1]) {
            case 1:
                return new vge();
            case 2:
                return new p2f(zzg);
            case 3:
                return new ybf(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", oge.class});
            case 4:
                return zzg;
            case 5:
                jbf jbfVar2 = zzh;
                if (jbfVar2 == null) {
                    synchronized (vge.class) {
                        jbf jbfVar3 = zzh;
                        jbfVar = jbfVar3;
                        if (jbfVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
                            jbfVar = obj;
                        }
                    }
                    return jbfVar;
                }
                return jbfVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                oad.b();
                break;
        }
        return null;
    }

    public final void j(yge ygeVar) {
        this.zzd = ygeVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        int i;
        q4f q4fVar = this.zzf;
        if (!q4fVar.zza()) {
            int size = q4fVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzf = q4fVar.zza(i);
        }
        wse.a(arrayList, this.zzf);
    }
}
