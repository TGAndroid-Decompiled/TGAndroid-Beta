package defpackage;

import java.util.ArrayList;
public final class mw2 extends kkd {
    public final byte b;

    public mw2(String str, ekd ekdVar, int i, byte b) {
        super(str, ekdVar, i);
        this.b = b;
    }

    @Override
    public final void a() {
        byte b = this.b;
        ekd ekdVar = this.a;
        switch (b) {
            case 0:
                try {
                    ekdVar.b();
                    return;
                } catch (fkd e) {
                    pp4 pp4Var = ekdVar.d;
                    pp4Var.d(e);
                    ArrayList arrayList = (ArrayList) pp4Var.r();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        oe5 oe5Var = (oe5) obj;
                        try {
                            try {
                                cm.f3(new i17(oe5Var.c, (ekd) pp4Var.b, oe5Var.a, "connect error: ".concat(pe5.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            oe5Var.getClass();
                        }
                    }
                    return;
                }
            default:
                ekdVar.d();
                return;
        }
    }
}
