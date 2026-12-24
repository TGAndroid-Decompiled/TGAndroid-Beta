package defpackage;

import java.util.ArrayList;
public final class ev2 extends idd {
    public final byte b;

    public ev2(String str, cdd cddVar, int i, byte b) {
        super(str, cddVar, i);
        this.b = b;
    }

    @Override
    public final void a() {
        byte b = this.b;
        cdd cddVar = this.a;
        switch (b) {
            case 0:
                try {
                    cddVar.b();
                    return;
                } catch (ddd e) {
                    sl4 sl4Var = cddVar.d;
                    sl4Var.e(e);
                    ArrayList arrayList = (ArrayList) sl4Var.u();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ha5 ha5Var = (ha5) obj;
                        try {
                            try {
                                bm.g3(new rw6(ha5Var.c, (cdd) sl4Var.b, ha5Var.a, "connect error: ".concat(ia5.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            ha5Var.getClass();
                        }
                    }
                    return;
                }
            default:
                cddVar.d();
                return;
        }
    }
}
