package defpackage;

import java.util.ArrayList;
public final class dfe extends a1f {
    private static final dfe zzg;
    private static volatile q9f zzh;
    private int zzc;
    private gfe zzd;
    private ife zze;
    private x2f zzf = haf.d;

    static {
        dfe dfeVar = new dfe();
        zzg = dfeVar;
        a1f.g(dfe.class, dfeVar);
    }

    public static cfe l() {
        return (cfe) ((w0f) zzg.d(5));
    }

    @Override
    public final Object d(int i) {
        q9f q9fVar;
        switch (age.a[i - 1]) {
            case 1:
                return new dfe();
            case 2:
                return new w0f(zzg);
            case 3:
                return new faf(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", wee.class});
            case 4:
                return zzg;
            case 5:
                q9f q9fVar2 = zzh;
                if (q9fVar2 == null) {
                    synchronized (dfe.class) {
                        q9f q9fVar3 = zzh;
                        q9fVar = q9fVar3;
                        if (q9fVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
                            q9fVar = obj;
                        }
                    }
                    return q9fVar;
                }
                return q9fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                t8d.b();
                break;
        }
        return null;
    }

    public final void j(gfe gfeVar) {
        this.zzd = gfeVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        int i;
        x2f x2fVar = this.zzf;
        if (!x2fVar.zza()) {
            int size = x2fVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzf = x2fVar.zza(i);
        }
        dre.a(arrayList, this.zzf);
    }
}
