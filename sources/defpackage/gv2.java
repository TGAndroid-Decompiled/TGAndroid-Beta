package defpackage;

import java.util.ArrayList;
public final class gv2 extends bad {
    public final byte b;

    public gv2(String str, v9d v9dVar, int i, byte b) {
        super(str, v9dVar, i);
        this.b = b;
    }

    @Override
    public final void a() {
        byte b = this.b;
        v9d v9dVar = this.a;
        switch (b) {
            case 0:
                try {
                    v9dVar.b();
                    return;
                } catch (w9d e) {
                    wl4 wl4Var = v9dVar.d;
                    wl4Var.d(e);
                    ArrayList arrayList = (ArrayList) wl4Var.u();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        y95 y95Var = (y95) obj;
                        try {
                            try {
                                bm.f3(new nv6(y95Var.c, (v9d) wl4Var.b, y95Var.a, "connect error: ".concat(z95.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            y95Var.getClass();
                        }
                    }
                    return;
                }
            default:
                v9dVar.d();
                return;
        }
    }
}
