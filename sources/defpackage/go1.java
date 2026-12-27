package defpackage;
public final class go1 implements ihe {
    public final byte a;
    public final rx1 b;

    public go1(rx1 rx1Var, byte b) {
        this.a = b;
        this.b = rx1Var;
    }

    @Override
    public final Object run() {
        byte b = this.a;
        rx1 rx1Var = this.b;
        switch (b) {
            case 0:
                return rx1Var.getSimpleMenuOverlay();
            default:
                if (il6.e(65536) && xqd.c()) {
                    xqd xqdVar = rx1Var.C0;
                    if (xqdVar == null || xqdVar.e) {
                        if (rx1Var.getParentActivity() != null && xqd.c() && rx1Var.E0 != null && rx1Var.q1 != null) {
                            xqd xqdVar2 = rx1Var.C0;
                            if (xqdVar2 != null) {
                                an.F2(xqdVar2);
                            }
                            xqd xqdVar3 = new xqd(rx1Var.getParentActivity(), new xk1(rx1Var, r1, (byte) 5));
                            rx1Var.C0 = xqdVar3;
                            xqd[] xqdVarArr = {xqdVar3};
                            ew1 ew1Var = rx1Var.q1;
                            ew1Var.addView(xqdVar3, ew1Var.indexOfChild(rx1Var.E0) + 1, tzg.c(-1.0f, -1));
                        }
                    }
                    return rx1Var.C0;
                }
                return null;
        }
    }
}
