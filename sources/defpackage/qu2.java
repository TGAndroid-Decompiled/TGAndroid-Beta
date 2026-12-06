package defpackage;

import java.util.ArrayList;
public final class qu2 extends k7d {
    public final byte b;

    public qu2(String str, e7d e7dVar, int i, byte b) {
        super(str, e7dVar, i);
        this.b = b;
    }

    @Override
    public final void a() {
        byte b = this.b;
        e7d e7dVar = this.a;
        switch (b) {
            case 0:
                try {
                    e7dVar.b();
                    return;
                } catch (f7d e) {
                    dl4 dl4Var = e7dVar.d;
                    dl4Var.d(e);
                    ArrayList arrayList = (ArrayList) dl4Var.u();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        a85 a85Var = (a85) obj;
                        try {
                            try {
                                ul.e3(new vt6(a85Var.c, (e7d) dl4Var.b, a85Var.a, "connect error: ".concat(b85.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            a85Var.getClass();
                        }
                    }
                    return;
                }
            default:
                e7dVar.d();
                return;
        }
    }
}
