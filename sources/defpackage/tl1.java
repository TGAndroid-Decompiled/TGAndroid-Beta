package defpackage;
public final class tl1 implements hhc {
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
                if (mb6.e(65536) && hsb.c()) {
                    hsb hsbVar = ov1Var.y0;
                    if (hsbVar == null || hsbVar.e) {
                        if (ov1Var.getParentActivity() != null && hsb.c() && ov1Var.A0 != null && ov1Var.m1 != null) {
                            hsb hsbVar2 = ov1Var.y0;
                            if (hsbVar2 != null) {
                                gl.C2(hsbVar2);
                            }
                            hsb hsbVar3 = new hsb(ov1Var.getParentActivity(), new xj1(ov1Var, r1, (byte) 4));
                            ov1Var.y0 = hsbVar3;
                            hsb[] hsbVarArr = {hsbVar3};
                            cu1 cu1Var = ov1Var.m1;
                            cu1Var.addView(hsbVar3, cu1Var.indexOfChild(ov1Var.A0) + 1, rxe.c(-1.0f, -1));
                        }
                    }
                    return ov1Var.y0;
                }
                return null;
        }
    }
}
