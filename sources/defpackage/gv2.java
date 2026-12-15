package defpackage;

import java.util.ArrayList;
public final class gv2 extends q9d {
    public final byte b;

    public gv2(String str, k9d k9dVar, int i, byte b) {
        super(str, k9dVar, i);
        this.b = b;
    }

    @Override
    public final void a() {
        byte b = this.b;
        k9d k9dVar = this.a;
        switch (b) {
            case 0:
                try {
                    k9dVar.b();
                    return;
                } catch (l9d e) {
                    tl4 tl4Var = k9dVar.d;
                    tl4Var.d(e);
                    ArrayList arrayList = (ArrayList) tl4Var.u();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        v95 v95Var = (v95) obj;
                        try {
                            try {
                                bm.f3(new jv6(v95Var.c, (k9d) tl4Var.b, v95Var.a, "connect error: ".concat(w95.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            v95Var.getClass();
                        }
                    }
                    return;
                }
            default:
                k9dVar.d();
                return;
        }
    }
}
