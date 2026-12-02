package defpackage;

import java.util.ArrayList;
public final class lu2 extends o5d {
    public final byte b;

    public lu2(String str, i5d i5dVar, int i, byte b) {
        super(str, i5dVar, i);
        this.b = b;
    }

    @Override
    public final void a() {
        byte b = this.b;
        i5d i5dVar = this.a;
        switch (b) {
            case 0:
                try {
                    i5dVar.b();
                    return;
                } catch (j5d e) {
                    qk4 qk4Var = i5dVar.d;
                    qk4Var.f(e);
                    ArrayList arrayList = (ArrayList) qk4Var.u();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        l75 l75Var = (l75) obj;
                        try {
                            try {
                                ol.d3(new et6(l75Var.c, (i5d) qk4Var.b, l75Var.a, "connect error: ".concat(m75.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            l75Var.getClass();
                        }
                    }
                    return;
                }
            default:
                i5dVar.d();
                return;
        }
    }
}
