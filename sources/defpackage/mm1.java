package defpackage;
public final class mm1 implements iic {
    public final byte a;
    public final cw1 b;

    public mm1(cw1 cw1Var, byte b) {
        this.a = b;
        this.b = cw1Var;
    }

    @Override
    public final Object run() {
        byte b = this.a;
        cw1 cw1Var = this.b;
        switch (b) {
            case 0:
                return cw1Var.getSimpleMenuOverlay();
            default:
                if (hc6.e(65536) && ftb.c()) {
                    ftb ftbVar = cw1Var.y0;
                    if (ftbVar == null || ftbVar.e) {
                        if (cw1Var.getParentActivity() != null && ftb.c() && cw1Var.A0 != null && cw1Var.m1 != null) {
                            ftb ftbVar2 = cw1Var.y0;
                            if (ftbVar2 != null) {
                                pl.D2(ftbVar2);
                            }
                            ftb ftbVar3 = new ftb(cw1Var.getParentActivity(), new lk1(cw1Var, r1, (byte) 4));
                            cw1Var.y0 = ftbVar3;
                            ftb[] ftbVarArr = {ftbVar3};
                            qu1 qu1Var = cw1Var.m1;
                            qu1Var.addView(ftbVar3, qu1Var.indexOfChild(cw1Var.A0) + 1, sye.c(-1.0f, -1));
                        }
                    }
                    return cw1Var.y0;
                }
                return null;
        }
    }
}
