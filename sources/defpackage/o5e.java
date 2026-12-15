package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
public final class o5e extends the {
    private static final o5e zzb;
    private rie zzd = fqe.e;

    static {
        o5e o5eVar = new o5e();
        zzb = o5eVar;
        the.k(o5e.class, o5eVar);
    }

    public static h5e n() {
        return (h5e) zzb.f();
    }

    public static void o(o5e o5eVar, ArrayList arrayList) {
        rie rieVar = o5eVar.zzd;
        if (!((t7e) rieVar).a) {
            rieVar = rieVar.zzd(rieVar.size() << 1);
            o5eVar.zzd = rieVar;
        }
        Charset charset = yie.a;
        int size = arrayList.size();
        if (rieVar instanceof ArrayList) {
            ((ArrayList) rieVar).ensureCapacity(rieVar.size() + size);
        } else if (rieVar instanceof fqe) {
            fqe fqeVar = (fqe) rieVar;
            int i = fqeVar.c + size;
            int length = fqeVar.b.length;
            if (i > length) {
                if (length != 0) {
                    while (length < i) {
                        length = Math.max(((length * 3) / 2) + 1, 10);
                    }
                    fqeVar.b = Arrays.copyOf(fqeVar.b, length);
                } else {
                    fqeVar.b = new Object[Math.max(i, 10)];
                }
            }
        }
        int size2 = rieVar.size();
        int size3 = arrayList.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object obj = arrayList.get(i2);
            if (obj == null) {
                String n = io4.n(rieVar.size() - size2, "Element at index ", " is null.");
                int size4 = rieVar.size();
                while (true) {
                    size4--;
                    if (size4 >= size2) {
                        rieVar.remove(size4);
                    } else {
                        xad.f(n);
                        return;
                    }
                }
            } else {
                rieVar.add(obj);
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
                    return new vfe(zzb);
                }
                return new o5e();
            }
            return new lqe(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", a5e.class});
        }
        return (byte) 1;
    }
}
