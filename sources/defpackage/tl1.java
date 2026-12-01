package defpackage;
public final class tl1 implements khc {
    public final byte a;
    public final ov1 b;

    public tl1(ov1 ov1Var, byte b) {
        this.a = b;
        this.b = ov1Var;
    }

    @Override
    public final Object run() {
        byte b = this.a;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                return ov1Var.getSimpleMenuOverlay();
            default:
                if (mb6.e(65536) && ksb.c()) {
                    ksb ksbVar = ov1Var.y0;
                    if (ksbVar == null || ksbVar.e) {
                        if (ov1Var.getParentActivity() != null && ksb.c() && ov1Var.A0 != null && ov1Var.m1 != null) {
                            ksb ksbVar2 = ov1Var.y0;
                            if (ksbVar2 != null) {
                                gl.C2(ksbVar2);
                            }
                            ksb ksbVar3 = new ksb(ov1Var.getParentActivity(), new xj1(ov1Var, r1, (byte) 4));
                            ov1Var.y0 = ksbVar3;
                            ksb[] ksbVarArr = {ksbVar3};
                            cu1 cu1Var = ov1Var.m1;
                            cu1Var.addView(ksbVar3, cu1Var.indexOfChild(ov1Var.A0) + 1, uxe.c(-1.0f, -1));
                        }
                    }
                    return ov1Var.y0;
                }
                return null;
        }
    }
}
