package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
public final class g1e extends lde {
    private static final g1e zzb;
    private jee zzd = xle.e;

    static {
        g1e g1eVar = new g1e();
        zzb = g1eVar;
        lde.k(g1e.class, g1eVar);
    }

    public static z0e n() {
        return (z0e) zzb.f();
    }

    public static void o(g1e g1eVar, ArrayList arrayList) {
        jee jeeVar = g1eVar.zzd;
        if (!((l3e) jeeVar).a) {
            jeeVar = jeeVar.zzd(jeeVar.size() << 1);
            g1eVar.zzd = jeeVar;
        }
        Charset charset = qee.a;
        int size = arrayList.size();
        if (jeeVar instanceof ArrayList) {
            ((ArrayList) jeeVar).ensureCapacity(jeeVar.size() + size);
        } else if (jeeVar instanceof xle) {
            xle xleVar = (xle) jeeVar;
            int i = xleVar.c + size;
            int length = xleVar.b.length;
            if (i > length) {
                if (length != 0) {
                    while (length < i) {
                        length = Math.max(((length * 3) / 2) + 1, 10);
                    }
                    xleVar.b = Arrays.copyOf(xleVar.b, length);
                } else {
                    xleVar.b = new Object[Math.max(i, 10)];
                }
            }
        }
        int size2 = jeeVar.size();
        int size3 = arrayList.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object obj = arrayList.get(i2);
            if (obj == null) {
                String n = jg4.n(jeeVar.size() - size2, "Element at index ", " is null.");
                int size4 = jeeVar.size();
                while (true) {
                    size4--;
                    if (size4 >= size2) {
                        jeeVar.remove(size4);
                    } else {
                        h7d.j(n);
                        return;
                    }
                }
            } else {
                jeeVar.add(obj);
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
                    return new nbe(zzb);
                }
                return new g1e();
            }
            return new dme(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", s0e.class});
        }
        return (byte) 1;
    }
}
