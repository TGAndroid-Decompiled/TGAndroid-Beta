package defpackage;
public final class sm1 implements ekc {
    public final byte a;
    public final gw1 b;

    public sm1(gw1 gw1Var, byte b) {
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
                if (wc6.e(65536) && avb.c()) {
                    avb avbVar = gw1Var.y0;
                    if (avbVar == null || avbVar.e) {
                        if (gw1Var.getParentActivity() != null && avb.c() && gw1Var.A0 != null && gw1Var.m1 != null) {
                            avb avbVar2 = gw1Var.y0;
                            if (avbVar2 != null) {
                                ul.D2(avbVar2);
                            }
                            avb avbVar3 = new avb(gw1Var.getParentActivity(), new qk1(gw1Var, r1, (byte) 4));
                            gw1Var.y0 = avbVar3;
                            avb[] avbVarArr = {avbVar3};
                            uu1 uu1Var = gw1Var.m1;
                            uu1Var.addView(avbVar3, uu1Var.indexOfChild(gw1Var.A0) + 1, n0f.c(-1.0f, -1));
                        }
                    }
                    return gw1Var.y0;
                }
                return null;
        }
    }
}
