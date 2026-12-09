package defpackage;

import java.util.ArrayList;
public final class vu2 extends e8d {
    public final byte b;

    public vu2(String str, y7d y7dVar, int i, byte b) {
        super(str, y7dVar, i);
        this.b = b;
    }

    @Override
    public final void a() {
        byte b = this.b;
        y7d y7dVar = this.a;
        switch (b) {
            case 0:
                try {
                    y7dVar.b();
                    return;
                } catch (z7d e) {
                    hl4 hl4Var = y7dVar.d;
                    hl4Var.d(e);
                    ArrayList arrayList = (ArrayList) hl4Var.s();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        f95 f95Var = (f95) obj;
                        try {
                            try {
                                bm.f3(new av6(f95Var.c, (y7d) hl4Var.b, f95Var.a, "connect error: ".concat(g95.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            f95Var.getClass();
                        }
                    }
                    return;
                }
            default:
                y7dVar.d();
                return;
        }
    }
}
