package defpackage;

import java.util.ArrayList;
public final class gv2 extends z9d {
    public final byte b;

    public gv2(String str, t9d t9dVar, int i, byte b) {
        super(str, t9dVar, i);
        this.b = b;
    }

    @Override
    public final void a() {
        byte b = this.b;
        t9d t9dVar = this.a;
        switch (b) {
            case 0:
                try {
                    t9dVar.b();
                    return;
                } catch (u9d e) {
                    vl4 vl4Var = t9dVar.d;
                    vl4Var.d(e);
                    ArrayList arrayList = (ArrayList) vl4Var.u();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        x95 x95Var = (x95) obj;
                        try {
                            try {
                                bm.f3(new mv6(x95Var.c, (t9d) vl4Var.b, x95Var.a, "connect error: ".concat(y95.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            x95Var.getClass();
                        }
                    }
                    return;
                }
            default:
                t9dVar.d();
                return;
        }
    }
}
