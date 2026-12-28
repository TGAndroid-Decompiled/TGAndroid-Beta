package defpackage;

import java.util.ArrayList;
public final class pu2 extends pwf {
    public final byte b;

    public pu2(String str, jwf jwfVar, int i, byte b) {
        super(str, jwfVar, i);
        this.b = b;
    }

    @Override
    public final void a() {
        byte b = this.b;
        jwf jwfVar = this.a;
        switch (b) {
            case 0:
                try {
                    jwfVar.b();
                    return;
                } catch (kwf e) {
                    sm4 sm4Var = jwfVar.d;
                    sm4Var.e(e);
                    ArrayList arrayList = (ArrayList) sm4Var.u();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        mb5 mb5Var = (mb5) obj;
                        try {
                            try {
                                nm.h3(new qv6(mb5Var.c, (jwf) sm4Var.c, mb5Var.a, "connect error: ".concat(nb5.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            mb5Var.getClass();
                        }
                    }
                    return;
                }
            default:
                jwfVar.d();
                return;
        }
    }
}
