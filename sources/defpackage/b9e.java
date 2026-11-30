package defpackage;

import java.util.ArrayList;
public final class b9e extends bve {
    private static final b9e zzg;
    private static volatile r3f zzh;
    private int zzc;
    private e9e zzd;
    private g9e zze;
    private ywe zzf = i4f.d;

    static {
        b9e b9eVar = new b9e();
        zzg = b9eVar;
        bve.g(b9e.class, b9eVar);
    }

    public static a9e l() {
        return (a9e) ((xue) zzg.d(5));
    }

    @Override
    public final Object d(int i) {
        r3f r3fVar;
        switch (y9e.a[i - 1]) {
            case 1:
                return new b9e();
            case 2:
                return new xue(zzg);
            case 3:
                return new g4f(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", u8e.class});
            case 4:
                return zzg;
            case 5:
                r3f r3fVar2 = zzh;
                if (r3fVar2 == null) {
                    synchronized (b9e.class) {
                        r3f r3fVar3 = zzh;
                        r3fVar = r3fVar3;
                        if (r3fVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
                            r3fVar = obj;
                        }
                    }
                    return r3fVar;
                }
                return r3fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                m6d.a();
                break;
        }
        return null;
    }

    public final void j(e9e e9eVar) {
        this.zzd = e9eVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        int i;
        ywe yweVar = this.zzf;
        if (!yweVar.zza()) {
            int size = yweVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzf = yweVar.zza(i);
        }
        ele.a(arrayList, this.zzf);
    }
}
