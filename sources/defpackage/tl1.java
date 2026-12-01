package defpackage;
public final class tl1 implements nhc {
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
                if (mb6.e(65536) && msb.c()) {
                    msb msbVar = ov1Var.y0;
                    if (msbVar == null || msbVar.e) {
                        if (ov1Var.getParentActivity() != null && msb.c() && ov1Var.A0 != null && ov1Var.m1 != null) {
                            msb msbVar2 = ov1Var.y0;
                            if (msbVar2 != null) {
                                gl.C2(msbVar2);
                            }
                            msb msbVar3 = new msb(ov1Var.getParentActivity(), new xj1(ov1Var, r1, (byte) 4));
                            ov1Var.y0 = msbVar3;
                            msb[] msbVarArr = {msbVar3};
                            cu1 cu1Var = ov1Var.m1;
                            cu1Var.addView(msbVar3, cu1Var.indexOfChild(ov1Var.A0) + 1, vxe.c(-1.0f, -1));
                        }
                    }
                    return ov1Var.y0;
                }
                return null;
        }
    }
}
