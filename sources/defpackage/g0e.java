package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
public final class g0e extends mce {
    private static final g0e zzb;
    private kde zzd = yke.e;

    static {
        g0e g0eVar = new g0e();
        zzb = g0eVar;
        mce.k(g0e.class, g0eVar);
    }

    public static zzd n() {
        return (zzd) zzb.f();
    }

    public static void o(g0e g0eVar, ArrayList arrayList) {
        kde kdeVar = g0eVar.zzd;
        if (!((l2e) kdeVar).a) {
            kdeVar = kdeVar.zzd(kdeVar.size() << 1);
            g0eVar.zzd = kdeVar;
        }
        Charset charset = rde.a;
        int size = arrayList.size();
        if (kdeVar instanceof ArrayList) {
            ((ArrayList) kdeVar).ensureCapacity(kdeVar.size() + size);
        } else if (kdeVar instanceof yke) {
            yke ykeVar = (yke) kdeVar;
            int i = ykeVar.c + size;
            int length = ykeVar.b.length;
            if (i > length) {
                if (length != 0) {
                    while (length < i) {
                        length = Math.max(((length * 3) / 2) + 1, 10);
                    }
                    ykeVar.b = Arrays.copyOf(ykeVar.b, length);
                } else {
                    ykeVar.b = new Object[Math.max(i, 10)];
                }
            }
        }
        int size2 = kdeVar.size();
        int size3 = arrayList.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object obj = arrayList.get(i2);
            if (obj == null) {
                String o = nf4.o(kdeVar.size() - size2, "Element at index ", " is null.");
                int size4 = kdeVar.size();
                while (true) {
                    size4--;
                    if (size4 >= size2) {
                        kdeVar.remove(size4);
                    } else {
                        u5d.j(o);
                        return;
                    }
                }
            } else {
                kdeVar.add(obj);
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
                    return new oae(zzb);
                }
                return new g0e();
            }
            return new ele(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", szd.class});
        }
        return (byte) 1;
    }
}
