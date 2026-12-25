package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
public final class qvf extends y5g {
    private static final qvf zzb;
    private int zzd;
    private lxf zze;
    private long zzf;
    private int zzg;
    private g6g zzh;
    private g6g zzi;
    private g6g zzj;
    private g6g zzk;

    static {
        qvf qvfVar = new qvf();
        zzb = qvfVar;
        y5g.e(qvf.class, qvfVar);
    }

    public qvf() {
        u7g u7gVar = u7g.d;
        this.zzh = u7gVar;
        this.zzi = u7gVar;
        this.zzj = u7gVar;
        this.zzk = u7gVar;
    }

    public static ovf l() {
        return (ovf) zzb.j();
    }

    public static void m(qvf qvfVar, lxf lxfVar) {
        qvfVar.zze = lxfVar;
        qvfVar.zzd |= 1;
    }

    public static void n(qvf qvfVar, long j) {
        qvfVar.zzd |= 2;
        qvfVar.zzf = j;
    }

    public static void o(qvf qvfVar, ArrayList arrayList) {
        g6g g6gVar = qvfVar.zzh;
        if (!((o4g) g6gVar).a) {
            g6gVar = y5g.b(g6gVar);
            qvfVar.zzh = g6gVar;
        }
        Charset charset = h6g.a;
        if (g6gVar instanceof ArrayList) {
            ((ArrayList) g6gVar).ensureCapacity(arrayList.size() + g6gVar.size());
        }
        int size = g6gVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String p = pl4.p(g6gVar.size() - size, "Element at index ", " is null.");
                int size3 = g6gVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        g6gVar.remove(size3);
                    } else {
                        pod.j(p);
                        return;
                    }
                }
            } else {
                g6gVar.add(obj);
            }
        }
    }

    public static void p(qvf qvfVar, ArrayList arrayList) {
        g6g g6gVar = qvfVar.zzi;
        if (!((o4g) g6gVar).a) {
            g6gVar = y5g.b(g6gVar);
            qvfVar.zzi = g6gVar;
        }
        Charset charset = h6g.a;
        if (g6gVar instanceof ArrayList) {
            ((ArrayList) g6gVar).ensureCapacity(arrayList.size() + g6gVar.size());
        }
        int size = g6gVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String p = pl4.p(g6gVar.size() - size, "Element at index ", " is null.");
                int size3 = g6gVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        g6gVar.remove(size3);
                    } else {
                        pod.j(p);
                        return;
                    }
                }
            } else {
                g6gVar.add(obj);
            }
        }
    }

    public static void q(qvf qvfVar, ArrayList arrayList) {
        g6g g6gVar = qvfVar.zzj;
        if (!((o4g) g6gVar).a) {
            g6gVar = y5g.b(g6gVar);
            qvfVar.zzj = g6gVar;
        }
        Charset charset = h6g.a;
        if (g6gVar instanceof ArrayList) {
            ((ArrayList) g6gVar).ensureCapacity(arrayList.size() + g6gVar.size());
        }
        int size = g6gVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String p = pl4.p(g6gVar.size() - size, "Element at index ", " is null.");
                int size3 = g6gVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        g6gVar.remove(size3);
                    } else {
                        pod.j(p);
                        return;
                    }
                }
            } else {
                g6gVar.add(obj);
            }
        }
    }

    public static void r(qvf qvfVar, ArrayList arrayList) {
        g6g g6gVar = qvfVar.zzk;
        if (!((o4g) g6gVar).a) {
            g6gVar = y5g.b(g6gVar);
            qvfVar.zzk = g6gVar;
        }
        Charset charset = h6g.a;
        if (g6gVar instanceof ArrayList) {
            ((ArrayList) g6gVar).ensureCapacity(arrayList.size() + g6gVar.size());
        }
        int size = g6gVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String p = pl4.p(g6gVar.size() - size, "Element at index ", " is null.");
                int size3 = g6gVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        g6gVar.remove(size3);
                    } else {
                        pod.j(p);
                        return;
                    }
                }
            } else {
                g6gVar.add(obj);
            }
        }
    }

    @Override
    public final Object h(int i, y5g y5gVar) {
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
                    return new x5g(zzb);
                }
                return new qvf();
            }
            return new v7g(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001ဉ\u0000\u0002စ\u0001\u0003᠌\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", h5g.y, "zzh", mvf.class, "zzi", ivf.class, "zzj", zvf.class, "zzk", uvf.class});
        }
        return (byte) 1;
    }
}
