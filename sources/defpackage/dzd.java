package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
public final class dzd extends jbe {
    private static final dzd zzb;
    private hce zzd = vje.e;

    static {
        dzd dzdVar = new dzd();
        zzb = dzdVar;
        jbe.k(dzd.class, dzdVar);
    }

    public static wyd n() {
        return (wyd) zzb.f();
    }

    public static void o(dzd dzdVar, ArrayList arrayList) {
        hce hceVar = dzdVar.zzd;
        if (!((h1e) hceVar).a) {
            hceVar = hceVar.zzd(hceVar.size() << 1);
            dzdVar.zzd = hceVar;
        }
        Charset charset = oce.a;
        int size = arrayList.size();
        if (hceVar instanceof ArrayList) {
            ((ArrayList) hceVar).ensureCapacity(hceVar.size() + size);
        } else if (hceVar instanceof vje) {
            vje vjeVar = (vje) hceVar;
            int i = vjeVar.c + size;
            int length = vjeVar.b.length;
            if (i > length) {
                if (length != 0) {
                    while (length < i) {
                        length = Math.max(((length * 3) / 2) + 1, 10);
                    }
                    vjeVar.b = Arrays.copyOf(vjeVar.b, length);
                } else {
                    vjeVar.b = new Object[Math.max(i, 10)];
                }
            }
        }
        int size2 = hceVar.size();
        int size3 = arrayList.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object obj = arrayList.get(i2);
            if (obj == null) {
                String o = se4.o(hceVar.size() - size2, "Element at index ", " is null.");
                int size4 = hceVar.size();
                while (true) {
                    size4--;
                    if (size4 >= size2) {
                        hceVar.remove(size4);
                    } else {
                        p4d.j(o);
                        return;
                    }
                }
            } else {
                hceVar.add(obj);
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
                    return new l9e(zzb);
                }
                return new dzd();
            }
            return new bke(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", pyd.class});
        }
        return (byte) 1;
    }
}
