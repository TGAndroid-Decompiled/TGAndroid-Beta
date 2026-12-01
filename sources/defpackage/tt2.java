package defpackage;

import java.util.ArrayList;
public final class tt2 extends q4d {
    public final byte b;

    public tt2(String str, k4d k4dVar, int i, byte b) {
        super(str, k4dVar, i);
        this.b = b;
    }

    @Override
    public final void a() {
        byte b = this.b;
        k4d k4dVar = this.a;
        switch (b) {
            case 0:
                try {
                    k4dVar.b();
                    return;
                } catch (l4d e) {
                    wj4 wj4Var = k4dVar.d;
                    wj4Var.f(e);
                    ArrayList arrayList = (ArrayList) wj4Var.u();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        q65 q65Var = (q65) obj;
                        try {
                            try {
                                gl.d3(new ks6(q65Var.c, (k4d) wj4Var.b, q65Var.a, "connect error: ".concat(r65.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            q65Var.getClass();
                        }
                    }
                    return;
                }
            default:
                k4dVar.d();
                return;
        }
    }
}
