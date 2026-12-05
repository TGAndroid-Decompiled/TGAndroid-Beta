package defpackage;
public final class mm1 implements xjc {
    public final byte a;
    public final bw1 b;

    public mm1(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
    }

    @Override
    public final Object run() {
        byte b = this.a;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                return bw1Var.getSimpleMenuOverlay();
            default:
                if (rc6.e(65536) && tub.c()) {
                    tub tubVar = bw1Var.y0;
                    if (tubVar == null || tubVar.e) {
                        if (bw1Var.getParentActivity() != null && tub.c() && bw1Var.A0 != null && bw1Var.m1 != null) {
                            tub tubVar2 = bw1Var.y0;
                            if (tubVar2 != null) {
                                pl.D2(tubVar2);
                            }
                            tub tubVar3 = new tub(bw1Var.getParentActivity(), new kk1(bw1Var, r1, (byte) 4));
                            bw1Var.y0 = tubVar3;
                            tub[] tubVarArr = {tubVar3};
                            pu1 pu1Var = bw1Var.m1;
                            pu1Var.addView(tubVar3, pu1Var.indexOfChild(bw1Var.A0) + 1, j0f.c(-1.0f, -1));
                        }
                    }
                    return bw1Var.y0;
                }
                return null;
        }
    }
}
