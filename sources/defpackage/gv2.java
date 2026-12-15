package defpackage;

import java.util.ArrayList;
public final class gv2 extends dad {
    public final byte b;

    public gv2(String str, x9d x9dVar, int i, byte b) {
        super(str, x9dVar, i);
        this.b = b;
    }

    @Override
    public final void a() {
        byte b = this.b;
        x9d x9dVar = this.a;
        switch (b) {
            case 0:
                try {
                    x9dVar.b();
                    return;
                } catch (y9d e) {
                    wl4 wl4Var = x9dVar.d;
                    wl4Var.d(e);
                    ArrayList arrayList = (ArrayList) wl4Var.u();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        aa5 aa5Var = (aa5) obj;
                        try {
                            try {
                                bm.f3(new pv6(aa5Var.c, (x9d) wl4Var.b, aa5Var.a, "connect error: ".concat(ba5.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            aa5Var.getClass();
                        }
                    }
                    return;
                }
            default:
                x9dVar.d();
                return;
        }
    }
}
