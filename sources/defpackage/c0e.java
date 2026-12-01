package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
public final class c0e extends ice {
    private static final c0e zzb;
    private gde zzd = uke.e;

    static {
        c0e c0eVar = new c0e();
        zzb = c0eVar;
        ice.k(c0e.class, c0eVar);
    }

    public static vzd n() {
        return (vzd) zzb.f();
    }

    public static void o(c0e c0eVar, ArrayList arrayList) {
        gde gdeVar = c0eVar.zzd;
        if (!((h2e) gdeVar).a) {
            gdeVar = gdeVar.zzd(gdeVar.size() << 1);
            c0eVar.zzd = gdeVar;
        }
        Charset charset = nde.a;
        int size = arrayList.size();
        if (gdeVar instanceof ArrayList) {
            ((ArrayList) gdeVar).ensureCapacity(gdeVar.size() + size);
        } else if (gdeVar instanceof uke) {
            uke ukeVar = (uke) gdeVar;
            int i = ukeVar.c + size;
            int length = ukeVar.b.length;
            if (i > length) {
                if (length != 0) {
                    while (length < i) {
                        length = Math.max(((length * 3) / 2) + 1, 10);
                    }
                    ukeVar.b = Arrays.copyOf(ukeVar.b, length);
                } else {
                    ukeVar.b = new Object[Math.max(i, 10)];
                }
            }
        }
        int size2 = gdeVar.size();
        int size3 = arrayList.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object obj = arrayList.get(i2);
            if (obj == null) {
                String o = nf4.o(gdeVar.size() - size2, "Element at index ", " is null.");
                int size4 = gdeVar.size();
                while (true) {
                    size4--;
                    if (size4 >= size2) {
                        gdeVar.remove(size4);
                    } else {
                        p5d.j(o);
                        return;
                    }
                }
            } else {
                gdeVar.add(obj);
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
                    return new kae(zzb);
                }
                return new c0e();
            }
            return new ale(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", ozd.class});
        }
        return (byte) 1;
    }
}
