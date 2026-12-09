package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
public final class hif extends qsf {
    private static final hif zzb;
    private int zzd;
    private dkf zze;
    private long zzf;
    private int zzg;
    private ysf zzh;
    private ysf zzi;
    private ysf zzj;
    private ysf zzk;

    static {
        hif hifVar = new hif();
        zzb = hifVar;
        qsf.e(hif.class, hifVar);
    }

    public hif() {
        muf mufVar = muf.d;
        this.zzh = mufVar;
        this.zzi = mufVar;
        this.zzj = mufVar;
        this.zzk = mufVar;
    }

    public static fif l() {
        return (fif) zzb.j();
    }

    public static void m(hif hifVar, dkf dkfVar) {
        hifVar.zze = dkfVar;
        hifVar.zzd |= 1;
    }

    public static void n(hif hifVar, long j) {
        hifVar.zzd |= 2;
        hifVar.zzf = j;
    }

    public static void o(hif hifVar, ArrayList arrayList) {
        ysf ysfVar = hifVar.zzh;
        if (!((grf) ysfVar).a) {
            ysfVar = qsf.b(ysfVar);
            hifVar.zzh = ysfVar;
        }
        Charset charset = zsf.a;
        if (ysfVar instanceof ArrayList) {
            ((ArrayList) ysfVar).ensureCapacity(arrayList.size() + ysfVar.size());
        }
        int size = ysfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = bh4.n(ysfVar.size() - size, "Element at index ", " is null.");
                int size3 = ysfVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        ysfVar.remove(size3);
                    } else {
                        c9d.i(n);
                        return;
                    }
                }
            } else {
                ysfVar.add(obj);
            }
        }
    }

    public static void p(hif hifVar, ArrayList arrayList) {
        ysf ysfVar = hifVar.zzi;
        if (!((grf) ysfVar).a) {
            ysfVar = qsf.b(ysfVar);
            hifVar.zzi = ysfVar;
        }
        Charset charset = zsf.a;
        if (ysfVar instanceof ArrayList) {
            ((ArrayList) ysfVar).ensureCapacity(arrayList.size() + ysfVar.size());
        }
        int size = ysfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = bh4.n(ysfVar.size() - size, "Element at index ", " is null.");
                int size3 = ysfVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        ysfVar.remove(size3);
                    } else {
                        c9d.i(n);
                        return;
                    }
                }
            } else {
                ysfVar.add(obj);
            }
        }
    }

    public static void q(hif hifVar, ArrayList arrayList) {
        ysf ysfVar = hifVar.zzj;
        if (!((grf) ysfVar).a) {
            ysfVar = qsf.b(ysfVar);
            hifVar.zzj = ysfVar;
        }
        Charset charset = zsf.a;
        if (ysfVar instanceof ArrayList) {
            ((ArrayList) ysfVar).ensureCapacity(arrayList.size() + ysfVar.size());
        }
        int size = ysfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = bh4.n(ysfVar.size() - size, "Element at index ", " is null.");
                int size3 = ysfVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        ysfVar.remove(size3);
                    } else {
                        c9d.i(n);
                        return;
                    }
                }
            } else {
                ysfVar.add(obj);
            }
        }
    }

    public static void r(hif hifVar, ArrayList arrayList) {
        ysf ysfVar = hifVar.zzk;
        if (!((grf) ysfVar).a) {
            ysfVar = qsf.b(ysfVar);
            hifVar.zzk = ysfVar;
        }
        Charset charset = zsf.a;
        if (ysfVar instanceof ArrayList) {
            ((ArrayList) ysfVar).ensureCapacity(arrayList.size() + ysfVar.size());
        }
        int size = ysfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = bh4.n(ysfVar.size() - size, "Element at index ", " is null.");
                int size3 = ysfVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        ysfVar.remove(size3);
                    } else {
                        c9d.i(n);
                        return;
                    }
                }
            } else {
                ysfVar.add(obj);
            }
        }
    }

    @Override
    public final Object h(int i, qsf qsfVar) {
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
                    return new psf(zzb);
                }
                return new hif();
            }
            return new nuf(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001ဉ\u0000\u0002စ\u0001\u0003᠌\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", egf.y, "zzh", dif.class, "zzi", aif.class, "zzj", qif.class, "zzk", lif.class});
        }
        return (byte) 1;
    }
}
