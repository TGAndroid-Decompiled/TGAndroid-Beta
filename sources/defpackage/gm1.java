package defpackage;
public final class gm1 implements hic {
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
                if (fc6.e(65536) && etb.c()) {
                    etb etbVar = bw1Var.y0;
                    if (etbVar == null || etbVar.e) {
                        if (bw1Var.getParentActivity() != null && etb.c() && bw1Var.A0 != null && bw1Var.m1 != null) {
                            etb etbVar2 = bw1Var.y0;
                            if (etbVar2 != null) {
                                ol.C2(etbVar2);
                            }
                            etb etbVar3 = new etb(bw1Var.getParentActivity(), new kk1(bw1Var, r1, (byte) 4));
                            bw1Var.y0 = etbVar3;
                            etb[] etbVarArr = {etbVar3};
                            pu1 pu1Var = bw1Var.m1;
                            pu1Var.addView(etbVar3, pu1Var.indexOfChild(bw1Var.A0) + 1, sye.c(-1.0f, -1));
                        }
                    }
                    return bw1Var.y0;
                }
                return null;
        }
    }
}
