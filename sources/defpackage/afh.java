package defpackage;

import java.util.ArrayList;
public final class afh extends w0i {
    private static final afh zzg;
    private static volatile m9i zzh;
    private int zzc;
    private dfh zzd;
    private ffh zze;
    private u2i zzf = dai.d;

    static {
        afh afhVar = new afh();
        zzg = afhVar;
        w0i.g(afh.class, afhVar);
    }

    public static zeh l() {
        return (zeh) ((s0i) zzg.d(5));
    }

    @Override
    public final Object d(int i) {
        m9i m9iVar;
        switch (xfh.a[i - 1]) {
            case 1:
                return new afh();
            case 2:
                return new s0i(zzg);
            case 3:
                return new bai(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", teh.class});
            case 4:
                return zzg;
            case 5:
                m9i m9iVar2 = zzh;
                if (m9iVar2 == null) {
                    synchronized (afh.class) {
                        m9i m9iVar3 = zzh;
                        m9iVar = m9iVar3;
                        if (m9iVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
                            m9iVar = obj;
                        }
                    }
                    return m9iVar;
                }
                return m9iVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                scg.a();
                break;
        }
        return null;
    }

    public final void j(dfh dfhVar) {
        this.zzd = dfhVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        int i;
        u2i u2iVar = this.zzf;
        if (!u2iVar.zza()) {
            int size = u2iVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzf = u2iVar.zza(i);
        }
        zqh.a(arrayList, this.zzf);
    }
}
