package defpackage;
public final class gm1 implements iic {
    public final byte a;
    public final bw1 b;

    public gm1(bw1 bw1Var, byte b) {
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
                if (gc6.e(65536) && ftb.c()) {
                    ftb ftbVar = bw1Var.y0;
                    if (ftbVar == null || ftbVar.e) {
                        if (bw1Var.getParentActivity() != null && ftb.c() && bw1Var.A0 != null && bw1Var.m1 != null) {
                            ftb ftbVar2 = bw1Var.y0;
                            if (ftbVar2 != null) {
                                ol.C2(ftbVar2);
                            }
                            ftb ftbVar3 = new ftb(bw1Var.getParentActivity(), new kk1(bw1Var, r1, (byte) 4));
                            bw1Var.y0 = ftbVar3;
                            ftb[] ftbVarArr = {ftbVar3};
                            pu1 pu1Var = bw1Var.m1;
                            pu1Var.addView(ftbVar3, pu1Var.indexOfChild(bw1Var.A0) + 1, tye.c(-1.0f, -1));
                        }
                    }
                    return bw1Var.y0;
                }
                return null;
        }
    }
}
