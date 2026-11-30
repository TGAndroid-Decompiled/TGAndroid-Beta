package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
public final class rdf extends aof {
    private static final rdf zzb;
    private int zzd;
    private nff zze;
    private long zzf;
    private int zzg;
    private iof zzh;
    private iof zzi;
    private iof zzj;
    private iof zzk;

    static {
        rdf rdfVar = new rdf();
        zzb = rdfVar;
        aof.e(rdf.class, rdfVar);
    }

    public rdf() {
        wpf wpfVar = wpf.d;
        this.zzh = wpfVar;
        this.zzi = wpfVar;
        this.zzj = wpfVar;
        this.zzk = wpfVar;
    }

    public static pdf l() {
        return (pdf) zzb.j();
    }

    public static void m(rdf rdfVar, nff nffVar) {
        rdfVar.zze = nffVar;
        rdfVar.zzd |= 1;
    }

    public static void n(rdf rdfVar, long j) {
        rdfVar.zzd |= 2;
        rdfVar.zzf = j;
    }

    public static void o(rdf rdfVar, ArrayList arrayList) {
        iof iofVar = rdfVar.zzh;
        if (!((qmf) iofVar).a) {
            iofVar = aof.b(iofVar);
            rdfVar.zzh = iofVar;
        }
        Charset charset = jof.a;
        if (iofVar instanceof ArrayList) {
            ((ArrayList) iofVar).ensureCapacity(arrayList.size() + iofVar.size());
        }
        int size = iofVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String o = se4.o(iofVar.size() - size, "Element at index ", " is null.");
                int size3 = iofVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        iofVar.remove(size3);
                    } else {
                        p4d.j(o);
                        return;
                    }
                }
            } else {
                iofVar.add(obj);
            }
        }
    }

    public static void p(rdf rdfVar, ArrayList arrayList) {
        iof iofVar = rdfVar.zzi;
        if (!((qmf) iofVar).a) {
            iofVar = aof.b(iofVar);
            rdfVar.zzi = iofVar;
        }
        Charset charset = jof.a;
        if (iofVar instanceof ArrayList) {
            ((ArrayList) iofVar).ensureCapacity(arrayList.size() + iofVar.size());
        }
        int size = iofVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String o = se4.o(iofVar.size() - size, "Element at index ", " is null.");
                int size3 = iofVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        iofVar.remove(size3);
                    } else {
                        p4d.j(o);
                        return;
                    }
                }
            } else {
                iofVar.add(obj);
            }
        }
    }

    public static void q(rdf rdfVar, ArrayList arrayList) {
        iof iofVar = rdfVar.zzj;
        if (!((qmf) iofVar).a) {
            iofVar = aof.b(iofVar);
            rdfVar.zzj = iofVar;
        }
        Charset charset = jof.a;
        if (iofVar instanceof ArrayList) {
            ((ArrayList) iofVar).ensureCapacity(arrayList.size() + iofVar.size());
        }
        int size = iofVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String o = se4.o(iofVar.size() - size, "Element at index ", " is null.");
                int size3 = iofVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        iofVar.remove(size3);
                    } else {
                        p4d.j(o);
                        return;
                    }
                }
            } else {
                iofVar.add(obj);
            }
        }
    }

    public static void r(rdf rdfVar, ArrayList arrayList) {
        iof iofVar = rdfVar.zzk;
        if (!((qmf) iofVar).a) {
            iofVar = aof.b(iofVar);
            rdfVar.zzk = iofVar;
        }
        Charset charset = jof.a;
        if (iofVar instanceof ArrayList) {
            ((ArrayList) iofVar).ensureCapacity(arrayList.size() + iofVar.size());
        }
        int size = iofVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String o = se4.o(iofVar.size() - size, "Element at index ", " is null.");
                int size3 = iofVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        iofVar.remove(size3);
                    } else {
                        p4d.j(o);
                        return;
                    }
                }
            } else {
                iofVar.add(obj);
            }
        }
    }

    @Override
    public final Object h(int i, aof aofVar) {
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
                    return new znf(zzb);
                }
                return new rdf();
            }
            return new xpf(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001ဉ\u0000\u0002စ\u0001\u0003᠌\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", obf.y, "zzh", ndf.class, "zzi", jdf.class, "zzj", aef.class, "zzk", vdf.class});
        }
        return (byte) 1;
    }
}
