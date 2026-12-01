package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
public final class qef extends zof {
    private static final qef zzb;
    private int zzd;
    private mgf zze;
    private long zzf;
    private int zzg;
    private hpf zzh;
    private hpf zzi;
    private hpf zzj;
    private hpf zzk;

    static {
        qef qefVar = new qef();
        zzb = qefVar;
        zof.e(qef.class, qefVar);
    }

    public qef() {
        vqf vqfVar = vqf.d;
        this.zzh = vqfVar;
        this.zzi = vqfVar;
        this.zzj = vqfVar;
        this.zzk = vqfVar;
    }

    public static oef l() {
        return (oef) zzb.j();
    }

    public static void m(qef qefVar, mgf mgfVar) {
        qefVar.zze = mgfVar;
        qefVar.zzd |= 1;
    }

    public static void n(qef qefVar, long j) {
        qefVar.zzd |= 2;
        qefVar.zzf = j;
    }

    public static void o(qef qefVar, ArrayList arrayList) {
        hpf hpfVar = qefVar.zzh;
        if (!((pnf) hpfVar).a) {
            hpfVar = zof.b(hpfVar);
            qefVar.zzh = hpfVar;
        }
        Charset charset = ipf.a;
        if (hpfVar instanceof ArrayList) {
            ((ArrayList) hpfVar).ensureCapacity(arrayList.size() + hpfVar.size());
        }
        int size = hpfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String o = nf4.o(hpfVar.size() - size, "Element at index ", " is null.");
                int size3 = hpfVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        hpfVar.remove(size3);
                    } else {
                        p5d.j(o);
                        return;
                    }
                }
            } else {
                hpfVar.add(obj);
            }
        }
    }

    public static void p(qef qefVar, ArrayList arrayList) {
        hpf hpfVar = qefVar.zzi;
        if (!((pnf) hpfVar).a) {
            hpfVar = zof.b(hpfVar);
            qefVar.zzi = hpfVar;
        }
        Charset charset = ipf.a;
        if (hpfVar instanceof ArrayList) {
            ((ArrayList) hpfVar).ensureCapacity(arrayList.size() + hpfVar.size());
        }
        int size = hpfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String o = nf4.o(hpfVar.size() - size, "Element at index ", " is null.");
                int size3 = hpfVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        hpfVar.remove(size3);
                    } else {
                        p5d.j(o);
                        return;
                    }
                }
            } else {
                hpfVar.add(obj);
            }
        }
    }

    public static void q(qef qefVar, ArrayList arrayList) {
        hpf hpfVar = qefVar.zzj;
        if (!((pnf) hpfVar).a) {
            hpfVar = zof.b(hpfVar);
            qefVar.zzj = hpfVar;
        }
        Charset charset = ipf.a;
        if (hpfVar instanceof ArrayList) {
            ((ArrayList) hpfVar).ensureCapacity(arrayList.size() + hpfVar.size());
        }
        int size = hpfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String o = nf4.o(hpfVar.size() - size, "Element at index ", " is null.");
                int size3 = hpfVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        hpfVar.remove(size3);
                    } else {
                        p5d.j(o);
                        return;
                    }
                }
            } else {
                hpfVar.add(obj);
            }
        }
    }

    public static void r(qef qefVar, ArrayList arrayList) {
        hpf hpfVar = qefVar.zzk;
        if (!((pnf) hpfVar).a) {
            hpfVar = zof.b(hpfVar);
            qefVar.zzk = hpfVar;
        }
        Charset charset = ipf.a;
        if (hpfVar instanceof ArrayList) {
            ((ArrayList) hpfVar).ensureCapacity(arrayList.size() + hpfVar.size());
        }
        int size = hpfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String o = nf4.o(hpfVar.size() - size, "Element at index ", " is null.");
                int size3 = hpfVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        hpfVar.remove(size3);
                    } else {
                        p5d.j(o);
                        return;
                    }
                }
            } else {
                hpfVar.add(obj);
            }
        }
    }

    @Override
    public final Object h(int i, zof zofVar) {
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
                    return new yof(zzb);
                }
                return new qef();
            }
            return new wqf(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001ဉ\u0000\u0002စ\u0001\u0003᠌\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", ncf.y, "zzh", mef.class, "zzi", ief.class, "zzj", zef.class, "zzk", uef.class});
        }
        return (byte) 1;
    }
}
