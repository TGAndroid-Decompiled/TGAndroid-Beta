package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
public final class nnf extends xxf {
    private static final nnf zzb;
    private int zzd;
    private jpf zze;
    private long zzf;
    private int zzg;
    private fyf zzh;
    private fyf zzi;
    private fyf zzj;
    private fyf zzk;

    static {
        nnf nnfVar = new nnf();
        zzb = nnfVar;
        xxf.e(nnf.class, nnfVar);
    }

    public nnf() {
        tzf tzfVar = tzf.d;
        this.zzh = tzfVar;
        this.zzi = tzfVar;
        this.zzj = tzfVar;
        this.zzk = tzfVar;
    }

    public static lnf l() {
        return (lnf) zzb.j();
    }

    public static void m(nnf nnfVar, jpf jpfVar) {
        nnfVar.zze = jpfVar;
        nnfVar.zzd |= 1;
    }

    public static void n(nnf nnfVar, long j) {
        nnfVar.zzd |= 2;
        nnfVar.zzf = j;
    }

    public static void o(nnf nnfVar, ArrayList arrayList) {
        fyf fyfVar = nnfVar.zzh;
        if (!((nwf) fyfVar).a) {
            fyfVar = xxf.b(fyfVar);
            nnfVar.zzh = fyfVar;
        }
        Charset charset = gyf.a;
        if (fyfVar instanceof ArrayList) {
            ((ArrayList) fyfVar).ensureCapacity(arrayList.size() + fyfVar.size());
        }
        int size = fyfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = ho4.n(fyfVar.size() - size, "Element at index ", " is null.");
                int size3 = fyfVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        fyfVar.remove(size3);
                    } else {
                        hed.f(n);
                        return;
                    }
                }
            } else {
                fyfVar.add(obj);
            }
        }
    }

    public static void p(nnf nnfVar, ArrayList arrayList) {
        fyf fyfVar = nnfVar.zzi;
        if (!((nwf) fyfVar).a) {
            fyfVar = xxf.b(fyfVar);
            nnfVar.zzi = fyfVar;
        }
        Charset charset = gyf.a;
        if (fyfVar instanceof ArrayList) {
            ((ArrayList) fyfVar).ensureCapacity(arrayList.size() + fyfVar.size());
        }
        int size = fyfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = ho4.n(fyfVar.size() - size, "Element at index ", " is null.");
                int size3 = fyfVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        fyfVar.remove(size3);
                    } else {
                        hed.f(n);
                        return;
                    }
                }
            } else {
                fyfVar.add(obj);
            }
        }
    }

    public static void q(nnf nnfVar, ArrayList arrayList) {
        fyf fyfVar = nnfVar.zzj;
        if (!((nwf) fyfVar).a) {
            fyfVar = xxf.b(fyfVar);
            nnfVar.zzj = fyfVar;
        }
        Charset charset = gyf.a;
        if (fyfVar instanceof ArrayList) {
            ((ArrayList) fyfVar).ensureCapacity(arrayList.size() + fyfVar.size());
        }
        int size = fyfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = ho4.n(fyfVar.size() - size, "Element at index ", " is null.");
                int size3 = fyfVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        fyfVar.remove(size3);
                    } else {
                        hed.f(n);
                        return;
                    }
                }
            } else {
                fyfVar.add(obj);
            }
        }
    }

    public static void r(nnf nnfVar, ArrayList arrayList) {
        fyf fyfVar = nnfVar.zzk;
        if (!((nwf) fyfVar).a) {
            fyfVar = xxf.b(fyfVar);
            nnfVar.zzk = fyfVar;
        }
        Charset charset = gyf.a;
        if (fyfVar instanceof ArrayList) {
            ((ArrayList) fyfVar).ensureCapacity(arrayList.size() + fyfVar.size());
        }
        int size = fyfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = ho4.n(fyfVar.size() - size, "Element at index ", " is null.");
                int size3 = fyfVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        fyfVar.remove(size3);
                    } else {
                        hed.f(n);
                        return;
                    }
                }
            } else {
                fyfVar.add(obj);
            }
        }
    }

    @Override
    public final Object h(int i, xxf xxfVar) {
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
                    return new wxf(zzb);
                }
                return new nnf();
            }
            return new uzf(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001ဉ\u0000\u0002စ\u0001\u0003᠌\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", klf.y, "zzh", jnf.class, "zzi", fnf.class, "zzj", wnf.class, "zzk", rnf.class});
        }
        return (byte) 1;
    }
}
