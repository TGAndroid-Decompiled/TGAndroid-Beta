package defpackage;

import java.util.ArrayList;
public final class mu2 extends d7d {
    public final byte b;

    public mu2(String str, x6d x6dVar, int i, byte b) {
        super(str, x6dVar, i);
        this.b = b;
    }

    @Override
    public final void a() {
        byte b = this.b;
        x6d x6dVar = this.a;
        switch (b) {
            case 0:
                try {
                    x6dVar.b();
                    return;
                } catch (y6d e) {
                    bl4 bl4Var = x6dVar.d;
                    bl4Var.e(e);
                    ArrayList arrayList = (ArrayList) bl4Var.u();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        u75 u75Var = (u75) obj;
                        try {
                            try {
                                pl.e3(new pt6(u75Var.c, (x6d) bl4Var.b, u75Var.a, "connect error: ".concat(v75.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            u75Var.getClass();
                        }
                    }
                    return;
                }
            default:
                x6dVar.d();
                return;
        }
    }
}
