package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
public final class uff extends dqf {
    private static final uff zzb;
    private int zzd;
    private qhf zze;
    private long zzf;
    private int zzg;
    private lqf zzh;
    private lqf zzi;
    private lqf zzj;
    private lqf zzk;

    static {
        uff uffVar = new uff();
        zzb = uffVar;
        dqf.e(uff.class, uffVar);
    }

    public uff() {
        zrf zrfVar = zrf.d;
        this.zzh = zrfVar;
        this.zzi = zrfVar;
        this.zzj = zrfVar;
        this.zzk = zrfVar;
    }

    public static sff l() {
        return (sff) zzb.j();
    }

    public static void m(uff uffVar, qhf qhfVar) {
        uffVar.zze = qhfVar;
        uffVar.zzd |= 1;
    }

    public static void n(uff uffVar, long j) {
        uffVar.zzd |= 2;
        uffVar.zzf = j;
    }

    public static void o(uff uffVar, ArrayList arrayList) {
        lqf lqfVar = uffVar.zzh;
        if (!((tof) lqfVar).a) {
            lqfVar = dqf.b(lqfVar);
            uffVar.zzh = lqfVar;
        }
        Charset charset = mqf.a;
        if (lqfVar instanceof ArrayList) {
            ((ArrayList) lqfVar).ensureCapacity(arrayList.size() + lqfVar.size());
        }
        int size = lqfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = jg4.n(lqfVar.size() - size, "Element at index ", " is null.");
                int size3 = lqfVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        lqfVar.remove(size3);
                    } else {
                        h7d.j(n);
                        return;
                    }
                }
            } else {
                lqfVar.add(obj);
            }
        }
    }

    public static void p(uff uffVar, ArrayList arrayList) {
        lqf lqfVar = uffVar.zzi;
        if (!((tof) lqfVar).a) {
            lqfVar = dqf.b(lqfVar);
            uffVar.zzi = lqfVar;
        }
        Charset charset = mqf.a;
        if (lqfVar instanceof ArrayList) {
            ((ArrayList) lqfVar).ensureCapacity(arrayList.size() + lqfVar.size());
        }
        int size = lqfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = jg4.n(lqfVar.size() - size, "Element at index ", " is null.");
                int size3 = lqfVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        lqfVar.remove(size3);
                    } else {
                        h7d.j(n);
                        return;
                    }
                }
            } else {
                lqfVar.add(obj);
            }
        }
    }

    public static void q(uff uffVar, ArrayList arrayList) {
        lqf lqfVar = uffVar.zzj;
        if (!((tof) lqfVar).a) {
            lqfVar = dqf.b(lqfVar);
            uffVar.zzj = lqfVar;
        }
        Charset charset = mqf.a;
        if (lqfVar instanceof ArrayList) {
            ((ArrayList) lqfVar).ensureCapacity(arrayList.size() + lqfVar.size());
        }
        int size = lqfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = jg4.n(lqfVar.size() - size, "Element at index ", " is null.");
                int size3 = lqfVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        lqfVar.remove(size3);
                    } else {
                        h7d.j(n);
                        return;
                    }
                }
            } else {
                lqfVar.add(obj);
            }
        }
    }

    public static void r(uff uffVar, ArrayList arrayList) {
        lqf lqfVar = uffVar.zzk;
        if (!((tof) lqfVar).a) {
            lqfVar = dqf.b(lqfVar);
            uffVar.zzk = lqfVar;
        }
        Charset charset = mqf.a;
        if (lqfVar instanceof ArrayList) {
            ((ArrayList) lqfVar).ensureCapacity(arrayList.size() + lqfVar.size());
        }
        int size = lqfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = jg4.n(lqfVar.size() - size, "Element at index ", " is null.");
                int size3 = lqfVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        lqfVar.remove(size3);
                    } else {
                        h7d.j(n);
                        return;
                    }
                }
            } else {
                lqfVar.add(obj);
            }
        }
    }

    @Override
    public final Object h(int i, dqf dqfVar) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            return null;
                        }
                        return zzb;
                    }
                    return new cqf(zzb);
                }
                return new uff();
            }
            return new asf(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001ဉ\u0000\u0002စ\u0001\u0003᠌\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", rdf.y, "zzh", qff.class, "zzi", mff.class, "zzj", dgf.class, "zzk", yff.class});
        }
        return (byte) 1;
    }
}
