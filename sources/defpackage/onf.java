package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
public final class onf extends xxf {
    private static final onf zzb;
    private int zzd;
    private kpf zze;
    private long zzf;
    private int zzg;
    private fyf zzh;
    private fyf zzi;
    private fyf zzj;
    private fyf zzk;

    static {
        onf onfVar = new onf();
        zzb = onfVar;
        xxf.e(onf.class, onfVar);
    }

    public onf() {
        tzf tzfVar = tzf.d;
        this.zzh = tzfVar;
        this.zzi = tzfVar;
        this.zzj = tzfVar;
        this.zzk = tzfVar;
    }

    public static mnf l() {
        return (mnf) zzb.j();
    }

    public static void m(onf onfVar, kpf kpfVar) {
        onfVar.zze = kpfVar;
        onfVar.zzd |= 1;
    }

    public static void n(onf onfVar, long j) {
        onfVar.zzd |= 2;
        onfVar.zzf = j;
    }

    public static void o(onf onfVar, ArrayList arrayList) {
        fyf fyfVar = onfVar.zzh;
        if (!((nwf) fyfVar).a) {
            fyfVar = xxf.b(fyfVar);
            onfVar.zzh = fyfVar;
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
                        hed.e(n);
                        return;
                    }
                }
            } else {
                fyfVar.add(obj);
            }
        }
    }

    public static void p(onf onfVar, ArrayList arrayList) {
        fyf fyfVar = onfVar.zzi;
        if (!((nwf) fyfVar).a) {
            fyfVar = xxf.b(fyfVar);
            onfVar.zzi = fyfVar;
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
                        hed.e(n);
                        return;
                    }
                }
            } else {
                fyfVar.add(obj);
            }
        }
    }

    public static void q(onf onfVar, ArrayList arrayList) {
        fyf fyfVar = onfVar.zzj;
        if (!((nwf) fyfVar).a) {
            fyfVar = xxf.b(fyfVar);
            onfVar.zzj = fyfVar;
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
                        hed.e(n);
                        return;
                    }
                }
            } else {
                fyfVar.add(obj);
            }
        }
    }

    public static void r(onf onfVar, ArrayList arrayList) {
        fyf fyfVar = onfVar.zzk;
        if (!((nwf) fyfVar).a) {
            fyfVar = xxf.b(fyfVar);
            onfVar.zzk = fyfVar;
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
                        hed.e(n);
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
                return new onf();
            }
            return new uzf(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001ဉ\u0000\u0002စ\u0001\u0003᠌\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", llf.y, "zzh", knf.class, "zzi", gnf.class, "zzj", xnf.class, "zzk", snf.class});
        }
        return (byte) 1;
    }
}
