package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
public final class n6i extends vgi {
    private static final n6i zzb;
    private int zzd;
    private j8i zze;
    private long zzf;
    private int zzg;
    private dhi zzh;
    private dhi zzi;
    private dhi zzj;
    private dhi zzk;

    static {
        n6i n6iVar = new n6i();
        zzb = n6iVar;
        vgi.e(n6i.class, n6iVar);
    }

    public n6i() {
        rii riiVar = rii.d;
        this.zzh = riiVar;
        this.zzi = riiVar;
        this.zzj = riiVar;
        this.zzk = riiVar;
    }

    public static l6i l() {
        return (l6i) zzb.j();
    }

    public static void m(n6i n6iVar, j8i j8iVar) {
        n6iVar.zze = j8iVar;
        n6iVar.zzd |= 1;
    }

    public static void n(n6i n6iVar, long j) {
        n6iVar.zzd |= 2;
        n6iVar.zzf = j;
    }

    public static void o(n6i n6iVar, ArrayList arrayList) {
        dhi dhiVar = n6iVar.zzh;
        if (!((lfi) dhiVar).a) {
            dhiVar = vgi.b(dhiVar);
            n6iVar.zzh = dhiVar;
        }
        Charset charset = ehi.a;
        if (dhiVar instanceof ArrayList) {
            ((ArrayList) dhiVar).ensureCapacity(arrayList.size() + dhiVar.size());
        }
        int size = dhiVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String p = rh4.p(dhiVar.size() - size, "Element at index ", " is null.");
                int size3 = dhiVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        dhiVar.remove(size3);
                    } else {
                        i1g.h(p);
                        return;
                    }
                }
            } else {
                dhiVar.add(obj);
            }
        }
    }

    public static void p(n6i n6iVar, ArrayList arrayList) {
        dhi dhiVar = n6iVar.zzi;
        if (!((lfi) dhiVar).a) {
            dhiVar = vgi.b(dhiVar);
            n6iVar.zzi = dhiVar;
        }
        Charset charset = ehi.a;
        if (dhiVar instanceof ArrayList) {
            ((ArrayList) dhiVar).ensureCapacity(arrayList.size() + dhiVar.size());
        }
        int size = dhiVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String p = rh4.p(dhiVar.size() - size, "Element at index ", " is null.");
                int size3 = dhiVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        dhiVar.remove(size3);
                    } else {
                        i1g.h(p);
                        return;
                    }
                }
            } else {
                dhiVar.add(obj);
            }
        }
    }

    public static void q(n6i n6iVar, ArrayList arrayList) {
        dhi dhiVar = n6iVar.zzj;
        if (!((lfi) dhiVar).a) {
            dhiVar = vgi.b(dhiVar);
            n6iVar.zzj = dhiVar;
        }
        Charset charset = ehi.a;
        if (dhiVar instanceof ArrayList) {
            ((ArrayList) dhiVar).ensureCapacity(arrayList.size() + dhiVar.size());
        }
        int size = dhiVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String p = rh4.p(dhiVar.size() - size, "Element at index ", " is null.");
                int size3 = dhiVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        dhiVar.remove(size3);
                    } else {
                        i1g.h(p);
                        return;
                    }
                }
            } else {
                dhiVar.add(obj);
            }
        }
    }

    public static void r(n6i n6iVar, ArrayList arrayList) {
        dhi dhiVar = n6iVar.zzk;
        if (!((lfi) dhiVar).a) {
            dhiVar = vgi.b(dhiVar);
            n6iVar.zzk = dhiVar;
        }
        Charset charset = ehi.a;
        if (dhiVar instanceof ArrayList) {
            ((ArrayList) dhiVar).ensureCapacity(arrayList.size() + dhiVar.size());
        }
        int size = dhiVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String p = rh4.p(dhiVar.size() - size, "Element at index ", " is null.");
                int size3 = dhiVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        dhiVar.remove(size3);
                    } else {
                        i1g.h(p);
                        return;
                    }
                }
            } else {
                dhiVar.add(obj);
            }
        }
    }

    @Override
    public final Object h(int i, vgi vgiVar) {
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
                    return new ugi(zzb);
                }
                return new n6i();
            }
            return new sii(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001ဉ\u0000\u0002စ\u0001\u0003᠌\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", egi.y, "zzh", j6i.class, "zzi", g6i.class, "zzj", w6i.class, "zzk", r6i.class});
        }
        return (byte) 1;
    }
}
