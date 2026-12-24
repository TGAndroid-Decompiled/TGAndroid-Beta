package defpackage;

import java.util.ArrayList;
public final class eue extends bgf {
    private static final eue zzg;
    private static volatile qof zzh;
    private int zzc;
    private hue zzd;
    private jue zze;
    private yhf zzf = hpf.d;

    static {
        eue eueVar = new eue();
        zzg = eueVar;
        bgf.g(eue.class, eueVar);
    }

    public static due l() {
        return (due) ((xff) zzg.d(5));
    }

    @Override
    public final Object d(int i) {
        qof qofVar;
        switch (bve.a[i - 1]) {
            case 1:
                return new eue();
            case 2:
                return new xff(zzg);
            case 3:
                return new fpf(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", xte.class});
            case 4:
                return zzg;
            case 5:
                qof qofVar2 = zzh;
                if (qofVar2 == null) {
                    synchronized (eue.class) {
                        qof qofVar3 = zzh;
                        qofVar = qofVar3;
                        if (qofVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
                            qofVar = obj;
                        }
                    }
                    return qofVar;
                }
                return qofVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                uod.b();
                break;
        }
        return null;
    }

    public final void j(hue hueVar) {
        this.zzd = hueVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        int i;
        yhf yhfVar = this.zzf;
        if (!yhfVar.zza()) {
            int size = yhfVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzf = yhfVar.zza(i);
        }
        e6f.a(arrayList, this.zzf);
    }
}
