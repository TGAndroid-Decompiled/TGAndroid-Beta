package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
public final class ohf extends xrf {
    private static final ohf zzb;
    private int zzd;
    private kjf zze;
    private long zzf;
    private int zzg;
    private fsf zzh;
    private fsf zzi;
    private fsf zzj;
    private fsf zzk;

    static {
        ohf ohfVar = new ohf();
        zzb = ohfVar;
        xrf.e(ohf.class, ohfVar);
    }

    public ohf() {
        ttf ttfVar = ttf.d;
        this.zzh = ttfVar;
        this.zzi = ttfVar;
        this.zzj = ttfVar;
        this.zzk = ttfVar;
    }

    public static mhf l() {
        return (mhf) zzb.j();
    }

    public static void m(ohf ohfVar, kjf kjfVar) {
        ohfVar.zze = kjfVar;
        ohfVar.zzd |= 1;
    }

    public static void n(ohf ohfVar, long j) {
        ohfVar.zzd |= 2;
        ohfVar.zzf = j;
    }

    public static void o(ohf ohfVar, ArrayList arrayList) {
        fsf fsfVar = ohfVar.zzh;
        if (!((nqf) fsfVar).a) {
            fsfVar = xrf.b(fsfVar);
            ohfVar.zzh = fsfVar;
        }
        Charset charset = gsf.a;
        if (fsfVar instanceof ArrayList) {
            ((ArrayList) fsfVar).ensureCapacity(arrayList.size() + fsfVar.size());
        }
        int size = fsfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = xg4.n(fsfVar.size() - size, "Element at index ", " is null.");
                int size3 = fsfVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        fsfVar.remove(size3);
                    } else {
                        i8d.i(n);
                        return;
                    }
                }
            } else {
                fsfVar.add(obj);
            }
        }
    }

    public static void p(ohf ohfVar, ArrayList arrayList) {
        fsf fsfVar = ohfVar.zzi;
        if (!((nqf) fsfVar).a) {
            fsfVar = xrf.b(fsfVar);
            ohfVar.zzi = fsfVar;
        }
        Charset charset = gsf.a;
        if (fsfVar instanceof ArrayList) {
            ((ArrayList) fsfVar).ensureCapacity(arrayList.size() + fsfVar.size());
        }
        int size = fsfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = xg4.n(fsfVar.size() - size, "Element at index ", " is null.");
                int size3 = fsfVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        fsfVar.remove(size3);
                    } else {
                        i8d.i(n);
                        return;
                    }
                }
            } else {
                fsfVar.add(obj);
            }
        }
    }

    public static void q(ohf ohfVar, ArrayList arrayList) {
        fsf fsfVar = ohfVar.zzj;
        if (!((nqf) fsfVar).a) {
            fsfVar = xrf.b(fsfVar);
            ohfVar.zzj = fsfVar;
        }
        Charset charset = gsf.a;
        if (fsfVar instanceof ArrayList) {
            ((ArrayList) fsfVar).ensureCapacity(arrayList.size() + fsfVar.size());
        }
        int size = fsfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = xg4.n(fsfVar.size() - size, "Element at index ", " is null.");
                int size3 = fsfVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        fsfVar.remove(size3);
                    } else {
                        i8d.i(n);
                        return;
                    }
                }
            } else {
                fsfVar.add(obj);
            }
        }
    }

    public static void r(ohf ohfVar, ArrayList arrayList) {
        fsf fsfVar = ohfVar.zzk;
        if (!((nqf) fsfVar).a) {
            fsfVar = xrf.b(fsfVar);
            ohfVar.zzk = fsfVar;
        }
        Charset charset = gsf.a;
        if (fsfVar instanceof ArrayList) {
            ((ArrayList) fsfVar).ensureCapacity(arrayList.size() + fsfVar.size());
        }
        int size = fsfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = xg4.n(fsfVar.size() - size, "Element at index ", " is null.");
                int size3 = fsfVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        fsfVar.remove(size3);
                    } else {
                        i8d.i(n);
                        return;
                    }
                }
            } else {
                fsfVar.add(obj);
            }
        }
    }

    @Override
    public final Object h(int i, xrf xrfVar) {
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
                    return new wrf(zzb);
                }
                return new ohf();
            }
            return new utf(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001ဉ\u0000\u0002စ\u0001\u0003᠌\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", lff.y, "zzh", khf.class, "zzi", ghf.class, "zzj", xhf.class, "zzk", shf.class});
        }
        return (byte) 1;
    }
}
