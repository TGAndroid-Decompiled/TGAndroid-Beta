package defpackage;

import java.util.ArrayList;
public final class tt2 extends o4d {
    public final byte b;

    public tt2(String str, i4d i4dVar, int i, byte b) {
        super(str, i4dVar, i);
        this.b = b;
    }

    @Override
    public final void a() {
        byte b = this.b;
        i4d i4dVar = this.a;
        switch (b) {
            case 0:
                try {
                    i4dVar.b();
                    return;
                } catch (j4d e) {
                    wj4 wj4Var = i4dVar.d;
                    wj4Var.f(e);
                    ArrayList arrayList = (ArrayList) wj4Var.u();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        r65 r65Var = (r65) obj;
                        try {
                            try {
                                gl.d3(new ls6(r65Var.c, (i4d) wj4Var.b, r65Var.a, "connect error: ".concat(s65.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            r65Var.getClass();
                        }
                    }
                    return;
                }
            default:
                i4dVar.d();
                return;
        }
    }
}
