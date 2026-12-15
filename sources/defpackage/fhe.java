package defpackage;

import java.util.ArrayList;
public final class fhe extends d3f {
    private static final fhe zzg;
    private static volatile tbf zzh;
    private int zzc;
    private ihe zzd;
    private khe zze;
    private a5f zzf = kcf.d;

    static {
        fhe fheVar = new fhe();
        zzg = fheVar;
        d3f.g(fhe.class, fheVar);
    }

    public static ehe l() {
        return (ehe) ((z2f) zzg.d(5));
    }

    @Override
    public final Object d(int i) {
        tbf tbfVar;
        switch (cie.a[i - 1]) {
            case 1:
                return new fhe();
            case 2:
                return new z2f(zzg);
            case 3:
                return new icf(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", yge.class});
            case 4:
                return zzg;
            case 5:
                tbf tbfVar2 = zzh;
                if (tbfVar2 == null) {
                    synchronized (fhe.class) {
                        tbf tbfVar3 = zzh;
                        tbfVar = tbfVar3;
                        if (tbfVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
                            tbfVar = obj;
                        }
                    }
                    return tbfVar;
                }
                return tbfVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                xad.b();
                break;
        }
        return null;
    }

    public final void j(ihe iheVar) {
        this.zzd = iheVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        int i;
        a5f a5fVar = this.zzf;
        if (!a5fVar.zza()) {
            int size = a5fVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzf = a5fVar.zza(i);
        }
        gte.a(arrayList, this.zzf);
    }
}
