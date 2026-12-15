package defpackage;
public final class tm1 implements pmc {
    public final byte a;
    public final gw1 b;

    public tm1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override
    public final Object run() {
        byte b = this.a;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                return gw1Var.getSimpleMenuOverlay();
            default:
                if (ye6.e(65536) && lxb.c()) {
                    lxb lxbVar = gw1Var.y0;
                    if (lxbVar == null || lxbVar.e) {
                        if (gw1Var.getParentActivity() != null && lxb.c() && gw1Var.A0 != null && gw1Var.m1 != null) {
                            lxb lxbVar2 = gw1Var.y0;
                            if (lxbVar2 != null) {
                                bm.E2(lxbVar2);
                            }
                            lxb lxbVar3 = new lxb(gw1Var.getParentActivity(), new hk1(gw1Var, r1, (byte) 3));
                            gw1Var.y0 = lxbVar3;
                            lxb[] lxbVarArr = {lxbVar3};
                            uu1 uu1Var = gw1Var.m1;
                            uu1Var.addView(lxbVar3, uu1Var.indexOfChild(gw1Var.A0) + 1, h3f.c(-1.0f, -1));
                        }
                    }
                    return gw1Var.y0;
                }
                return null;
        }
    }
}
