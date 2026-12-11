package defpackage;

import java.util.ArrayList;
public final class uu2 extends v7d {
    public final byte b;

    public uu2(String str, p7d p7dVar, int i, byte b) {
        super(str, p7dVar, i);
        this.b = b;
    }

    @Override
    public final void a() {
        byte b = this.b;
        p7d p7dVar = this.a;
        switch (b) {
            case 0:
                try {
                    p7dVar.b();
                    return;
                } catch (q7d e) {
                    hl4 hl4Var = p7dVar.d;
                    hl4Var.d(e);
                    ArrayList arrayList = (ArrayList) hl4Var.u();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        e95 e95Var = (e95) obj;
                        try {
                            try {
                                am.f3(new ou6(e95Var.c, (p7d) hl4Var.b, e95Var.a, "connect error: ".concat(f95.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            e95Var.getClass();
                        }
                    }
                    return;
                }
            default:
                p7dVar.d();
                return;
        }
    }
}
