package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
public final class lcf extends umf {
    private static final lcf zzb;
    private int zzd;
    private hef zze;
    private long zzf;
    private int zzg;
    private cnf zzh;
    private cnf zzi;
    private cnf zzj;
    private cnf zzk;

    static {
        lcf lcfVar = new lcf();
        zzb = lcfVar;
        umf.e(lcf.class, lcfVar);
    }

    public lcf() {
        qof qofVar = qof.d;
        this.zzh = qofVar;
        this.zzi = qofVar;
        this.zzj = qofVar;
        this.zzk = qofVar;
    }

    public static jcf l() {
        return (jcf) zzb.j();
    }

    public static void m(lcf lcfVar, hef hefVar) {
        lcfVar.zze = hefVar;
        lcfVar.zzd |= 1;
    }

    public static void n(lcf lcfVar, long j) {
        lcfVar.zzd |= 2;
        lcfVar.zzf = j;
    }

    public static void o(lcf lcfVar, ArrayList arrayList) {
        cnf cnfVar = lcfVar.zzh;
        if (!((klf) cnfVar).a) {
            cnfVar = umf.b(cnfVar);
            lcfVar.zzh = cnfVar;
        }
        Charset charset = dnf.a;
        if (cnfVar instanceof ArrayList) {
            ((ArrayList) cnfVar).ensureCapacity(arrayList.size() + cnfVar.size());
        }
        int size = cnfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = te4.n(cnfVar.size() - size, "Element at index ", " is null.");
                int size3 = cnfVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        cnfVar.remove(size3);
                    } else {
                        w3d.j(n);
                        return;
                    }
                }
            } else {
                cnfVar.add(obj);
            }
        }
    }

    public static void p(lcf lcfVar, ArrayList arrayList) {
        cnf cnfVar = lcfVar.zzi;
        if (!((klf) cnfVar).a) {
            cnfVar = umf.b(cnfVar);
            lcfVar.zzi = cnfVar;
        }
        Charset charset = dnf.a;
        if (cnfVar instanceof ArrayList) {
            ((ArrayList) cnfVar).ensureCapacity(arrayList.size() + cnfVar.size());
        }
        int size = cnfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = te4.n(cnfVar.size() - size, "Element at index ", " is null.");
                int size3 = cnfVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        cnfVar.remove(size3);
                    } else {
                        w3d.j(n);
                        return;
                    }
                }
            } else {
                cnfVar.add(obj);
            }
        }
    }

    public static void q(lcf lcfVar, ArrayList arrayList) {
        cnf cnfVar = lcfVar.zzj;
        if (!((klf) cnfVar).a) {
            cnfVar = umf.b(cnfVar);
            lcfVar.zzj = cnfVar;
        }
        Charset charset = dnf.a;
        if (cnfVar instanceof ArrayList) {
            ((ArrayList) cnfVar).ensureCapacity(arrayList.size() + cnfVar.size());
        }
        int size = cnfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = te4.n(cnfVar.size() - size, "Element at index ", " is null.");
                int size3 = cnfVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        cnfVar.remove(size3);
                    } else {
                        w3d.j(n);
                        return;
                    }
                }
            } else {
                cnfVar.add(obj);
            }
        }
    }

    public static void r(lcf lcfVar, ArrayList arrayList) {
        cnf cnfVar = lcfVar.zzk;
        if (!((klf) cnfVar).a) {
            cnfVar = umf.b(cnfVar);
            lcfVar.zzk = cnfVar;
        }
        Charset charset = dnf.a;
        if (cnfVar instanceof ArrayList) {
            ((ArrayList) cnfVar).ensureCapacity(arrayList.size() + cnfVar.size());
        }
        int size = cnfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = te4.n(cnfVar.size() - size, "Element at index ", " is null.");
                int size3 = cnfVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        cnfVar.remove(size3);
                    } else {
                        w3d.j(n);
                        return;
                    }
                }
            } else {
                cnfVar.add(obj);
            }
        }
    }

    @Override
    public final Object h(int i, umf umfVar) {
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
                    return new tmf(zzb);
                }
                return new lcf();
            }
            return new rof(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001ဉ\u0000\u0002စ\u0001\u0003᠌\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", iaf.y, "zzh", hcf.class, "zzi", dcf.class, "zzj", ucf.class, "zzk", pcf.class});
        }
        return (byte) 1;
    }
}
