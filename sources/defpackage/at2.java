package defpackage;

import java.util.ArrayList;
public final class at2 extends l3d {
    public final byte b;

    public at2(String str, f3d f3dVar, int i, byte b) {
        super(str, f3dVar, i);
        this.b = b;
    }

    @Override
    public final void a() {
        byte b = this.b;
        f3d f3dVar = this.a;
        switch (b) {
            case 0:
                try {
                    f3dVar.b();
                    return;
                } catch (g3d e) {
                    zi4 zi4Var = f3dVar.d;
                    zi4Var.d(e);
                    ArrayList arrayList = (ArrayList) zi4Var.u();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        t55 t55Var = (t55) obj;
                        try {
                            try {
                                hl.d3(new nr6(t55Var.c, (f3d) zi4Var.b, t55Var.a, "connect error: ".concat(u55.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            t55Var.getClass();
                        }
                    }
                    return;
                }
            default:
                f3dVar.d();
                return;
        }
    }
}
