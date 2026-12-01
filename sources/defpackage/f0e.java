package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
public final class f0e extends lce {
    private static final f0e zzb;
    private jde zzd = xke.e;

    static {
        f0e f0eVar = new f0e();
        zzb = f0eVar;
        lce.k(f0e.class, f0eVar);
    }

    public static yzd n() {
        return (yzd) zzb.f();
    }

    public static void o(f0e f0eVar, ArrayList arrayList) {
        jde jdeVar = f0eVar.zzd;
        if (!((k2e) jdeVar).a) {
            jdeVar = jdeVar.zzd(jdeVar.size() << 1);
            f0eVar.zzd = jdeVar;
        }
        Charset charset = qde.a;
        int size = arrayList.size();
        if (jdeVar instanceof ArrayList) {
            ((ArrayList) jdeVar).ensureCapacity(jdeVar.size() + size);
        } else if (jdeVar instanceof xke) {
            xke xkeVar = (xke) jdeVar;
            int i = xkeVar.c + size;
            int length = xkeVar.b.length;
            if (i > length) {
                if (length != 0) {
                    while (length < i) {
                        length = Math.max(((length * 3) / 2) + 1, 10);
                    }
                    xkeVar.b = Arrays.copyOf(xkeVar.b, length);
                } else {
                    xkeVar.b = new Object[Math.max(i, 10)];
                }
            }
        }
        int size2 = jdeVar.size();
        int size3 = arrayList.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object obj = arrayList.get(i2);
            if (obj == null) {
                String o = of4.o(jdeVar.size() - size2, "Element at index ", " is null.");
                int size4 = jdeVar.size();
                while (true) {
                    size4--;
                    if (size4 >= size2) {
                        jdeVar.remove(size4);
                    } else {
                        s5d.j(o);
                        return;
                    }
                }
            } else {
                jdeVar.add(obj);
            }
        }
    }

    @Override
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 == 5) {
                            return zzb;
                        }
                        throw null;
                    }
                    return new nae(zzb);
                }
                return new f0e();
            }
            return new dle(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", rzd.class});
        }
        return (byte) 1;
    }
}
