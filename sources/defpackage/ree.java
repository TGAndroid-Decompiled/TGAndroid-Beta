package defpackage;

import java.util.ArrayList;
public final class ree extends p0f {
    private static final ree zzg;
    private static volatile f9f zzh;
    private int zzc;
    private uee zzd;
    private wee zze;
    private m2f zzf = w9f.d;

    static {
        ree reeVar = new ree();
        zzg = reeVar;
        p0f.g(ree.class, reeVar);
    }

    public static qee l() {
        return (qee) ((l0f) zzg.d(5));
    }

    @Override
    public final Object d(int i) {
        f9f f9fVar;
        switch (ofe.a[i - 1]) {
            case 1:
                return new ree();
            case 2:
                return new l0f(zzg);
            case 3:
                return new u9f(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", kee.class});
            case 4:
                return zzg;
            case 5:
                f9f f9fVar2 = zzh;
                if (f9fVar2 == null) {
                    synchronized (ree.class) {
                        f9f f9fVar3 = zzh;
                        f9fVar = f9fVar3;
                        if (f9fVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
                            f9fVar = obj;
                        }
                    }
                    return f9fVar;
                }
                return f9fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                i8d.b();
                break;
        }
        return null;
    }

    public final void j(uee ueeVar) {
        this.zzd = ueeVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        int i;
        m2f m2fVar = this.zzf;
        if (!m2fVar.zza()) {
            int size = m2fVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzf = m2fVar.zza(i);
        }
        sqe.a(arrayList, this.zzf);
    }
}
