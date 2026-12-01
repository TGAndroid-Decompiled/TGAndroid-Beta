package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
public final class tef extends cpf {
    private static final tef zzb;
    private int zzd;
    private pgf zze;
    private long zzf;
    private int zzg;
    private kpf zzh;
    private kpf zzi;
    private kpf zzj;
    private kpf zzk;

    static {
        tef tefVar = new tef();
        zzb = tefVar;
        cpf.e(tef.class, tefVar);
    }

    public tef() {
        yqf yqfVar = yqf.d;
        this.zzh = yqfVar;
        this.zzi = yqfVar;
        this.zzj = yqfVar;
        this.zzk = yqfVar;
    }

    public static ref l() {
        return (ref) zzb.j();
    }

    public static void m(tef tefVar, pgf pgfVar) {
        tefVar.zze = pgfVar;
        tefVar.zzd |= 1;
    }

    public static void n(tef tefVar, long j) {
        tefVar.zzd |= 2;
        tefVar.zzf = j;
    }

    public static void o(tef tefVar, ArrayList arrayList) {
        kpf kpfVar = tefVar.zzh;
        if (!((snf) kpfVar).a) {
            kpfVar = cpf.b(kpfVar);
            tefVar.zzh = kpfVar;
        }
        Charset charset = lpf.a;
        if (kpfVar instanceof ArrayList) {
            ((ArrayList) kpfVar).ensureCapacity(arrayList.size() + kpfVar.size());
        }
        int size = kpfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String o = of4.o(kpfVar.size() - size, "Element at index ", " is null.");
                int size3 = kpfVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        kpfVar.remove(size3);
                    } else {
                        s5d.j(o);
                        return;
                    }
                }
            } else {
                kpfVar.add(obj);
            }
        }
    }

    public static void p(tef tefVar, ArrayList arrayList) {
        kpf kpfVar = tefVar.zzi;
        if (!((snf) kpfVar).a) {
            kpfVar = cpf.b(kpfVar);
            tefVar.zzi = kpfVar;
        }
        Charset charset = lpf.a;
        if (kpfVar instanceof ArrayList) {
            ((ArrayList) kpfVar).ensureCapacity(arrayList.size() + kpfVar.size());
        }
        int size = kpfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String o = of4.o(kpfVar.size() - size, "Element at index ", " is null.");
                int size3 = kpfVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        kpfVar.remove(size3);
                    } else {
                        s5d.j(o);
                        return;
                    }
                }
            } else {
                kpfVar.add(obj);
            }
        }
    }

    public static void q(tef tefVar, ArrayList arrayList) {
        kpf kpfVar = tefVar.zzj;
        if (!((snf) kpfVar).a) {
            kpfVar = cpf.b(kpfVar);
            tefVar.zzj = kpfVar;
        }
        Charset charset = lpf.a;
        if (kpfVar instanceof ArrayList) {
            ((ArrayList) kpfVar).ensureCapacity(arrayList.size() + kpfVar.size());
        }
        int size = kpfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String o = of4.o(kpfVar.size() - size, "Element at index ", " is null.");
                int size3 = kpfVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        kpfVar.remove(size3);
                    } else {
                        s5d.j(o);
                        return;
                    }
                }
            } else {
                kpfVar.add(obj);
            }
        }
    }

    public static void r(tef tefVar, ArrayList arrayList) {
        kpf kpfVar = tefVar.zzk;
        if (!((snf) kpfVar).a) {
            kpfVar = cpf.b(kpfVar);
            tefVar.zzk = kpfVar;
        }
        Charset charset = lpf.a;
        if (kpfVar instanceof ArrayList) {
            ((ArrayList) kpfVar).ensureCapacity(arrayList.size() + kpfVar.size());
        }
        int size = kpfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String o = of4.o(kpfVar.size() - size, "Element at index ", " is null.");
                int size3 = kpfVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        kpfVar.remove(size3);
                    } else {
                        s5d.j(o);
                        return;
                    }
                }
            } else {
                kpfVar.add(obj);
            }
        }
    }

    @Override
    public final Object h(int i, cpf cpfVar) {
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
                    return new bpf(zzb);
                }
                return new tef();
            }
            return new zqf(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001ဉ\u0000\u0002စ\u0001\u0003᠌\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", qcf.y, "zzh", pef.class, "zzi", lef.class, "zzj", cff.class, "zzk", xef.class});
        }
        return (byte) 1;
    }
}
