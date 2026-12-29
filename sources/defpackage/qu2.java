package defpackage;

import java.util.ArrayList;
public final class qu2 extends k0g {
    public final byte b;

    public qu2(String str, e0g e0gVar, int i, byte b) {
        super(str, e0gVar, i);
        this.b = b;
    }

    @Override
    public final void a() {
        byte b = this.b;
        e0g e0gVar = this.a;
        switch (b) {
            case 0:
                try {
                    e0gVar.b();
                    return;
                } catch (f0g e) {
                    tm4 tm4Var = e0gVar.d;
                    tm4Var.e(e);
                    ArrayList arrayList = (ArrayList) tm4Var.u();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ob5 ob5Var = (ob5) obj;
                        try {
                            try {
                                nm.h3(new ww6(ob5Var.c, (e0g) tm4Var.c, ob5Var.a, "connect error: ".concat(pb5.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            ob5Var.getClass();
                        }
                    }
                    return;
                }
            default:
                e0gVar.d();
                return;
        }
    }
}
