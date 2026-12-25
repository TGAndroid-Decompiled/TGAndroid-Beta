package defpackage;

import java.util.ArrayList;
public final class nx2 extends rld {
    public final byte b;

    public nx2(String str, lld lldVar, int i, byte b) {
        super(str, lldVar, i);
        this.b = b;
    }

    @Override
    public final void a() {
        byte b = this.b;
        lld lldVar = this.a;
        switch (b) {
            case 0:
                try {
                    lldVar.b();
                    return;
                } catch (mld e) {
                    tq4 tq4Var = lldVar.d;
                    tq4Var.d(e);
                    ArrayList arrayList = (ArrayList) tq4Var.r();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        uf5 uf5Var = (uf5) obj;
                        try {
                            try {
                                cn.g3(new g27(uf5Var.c, (lld) tq4Var.b, uf5Var.a, "connect error: ".concat(vf5.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            uf5Var.getClass();
                        }
                    }
                    return;
                }
            default:
                lldVar.d();
                return;
        }
    }
}
