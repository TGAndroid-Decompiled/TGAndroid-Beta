package defpackage;

import java.util.ArrayList;
public final class s3h extends oph {
    private static final s3h zzg;
    private static volatile eyh zzh;
    private int zzc;
    private v3h zzd;
    private x3h zze;
    private mrh zzf = wyh.d;

    static {
        s3h s3hVar = new s3h();
        zzg = s3hVar;
        oph.g(s3h.class, s3hVar);
    }

    public static r3h l() {
        return (r3h) ((kph) zzg.d(5));
    }

    @Override
    public final Object d(int i) {
        eyh eyhVar;
        switch (p4h.a[i - 1]) {
            case 1:
                return new s3h();
            case 2:
                return new kph(zzg);
            case 3:
                return new tyh(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", l3h.class});
            case 4:
                return zzg;
            case 5:
                eyh eyhVar2 = zzh;
                if (eyhVar2 == null) {
                    synchronized (s3h.class) {
                        eyh eyhVar3 = zzh;
                        eyhVar = eyhVar3;
                        if (eyhVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
                            eyhVar = obj;
                        }
                    }
                    return eyhVar;
                }
                return eyhVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                i1g.a();
                break;
        }
        return null;
    }

    public final void j(v3h v3hVar) {
        this.zzd = v3hVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        int i;
        mrh mrhVar = this.zzf;
        if (!mrhVar.zza()) {
            int size = mrhVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzf = mrhVar.zza(i);
        }
        rfh.a(arrayList, this.zzf);
    }
}
