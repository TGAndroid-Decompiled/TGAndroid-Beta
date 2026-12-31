package defpackage;

import java.util.ArrayList;
public final class at2 extends d8g {
    public final byte b;

    public at2(String str, x7g x7gVar, int i, byte b) {
        super(str, x7gVar, i);
        this.b = b;
    }

    @Override
    public final void a() {
        byte b = this.b;
        x7g x7gVar = this.a;
        switch (b) {
            case 0:
                try {
                    x7gVar.b();
                    return;
                } catch (y7g e) {
                    gk4 gk4Var = x7gVar.d;
                    gk4Var.g(e);
                    ArrayList arrayList = (ArrayList) gk4Var.v();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        u85 u85Var = (u85) obj;
                        try {
                            try {
                                pm.h3(new jt6(u85Var.c, (x7g) gk4Var.c, u85Var.a, "connect error: ".concat(v85.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            u85Var.getClass();
                        }
                    }
                    return;
                }
            default:
                x7gVar.d();
                return;
        }
    }
}
