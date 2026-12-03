package defpackage;

import java.util.ArrayList;
public final class lu2 extends n5d {
    public final byte b;

    public lu2(String str, h5d h5dVar, int i, byte b) {
        super(str, h5dVar, i);
        this.b = b;
    }

    @Override
    public final void a() {
        byte b = this.b;
        h5d h5dVar = this.a;
        switch (b) {
            case 0:
                try {
                    h5dVar.b();
                    return;
                } catch (i5d e) {
                    pk4 pk4Var = h5dVar.d;
                    pk4Var.f(e);
                    ArrayList arrayList = (ArrayList) pk4Var.u();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        k75 k75Var = (k75) obj;
                        try {
                            try {
                                ol.d3(new dt6(k75Var.c, (h5d) pk4Var.b, k75Var.a, "connect error: ".concat(l75.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            k75Var.getClass();
                        }
                    }
                    return;
                }
            default:
                h5dVar.d();
                return;
        }
    }
}
