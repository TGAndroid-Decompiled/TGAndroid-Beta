package defpackage;
public final class fm1 implements jfc {
    public final byte a;
    public final zv1 b;

    public fm1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override
    public final Object run() {
        byte b = this.a;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                return zv1Var.getSimpleMenuOverlay();
            default:
                if (ga6.e(65536) && iqb.c()) {
                    iqb iqbVar = zv1Var.y0;
                    if (iqbVar == null || iqbVar.e) {
                        if (zv1Var.getParentActivity() != null && iqb.c() && zv1Var.A0 != null && zv1Var.m1 != null) {
                            iqb iqbVar2 = zv1Var.y0;
                            if (iqbVar2 != null) {
                                hm.B2(iqbVar2);
                            }
                            iqb iqbVar3 = new iqb(zv1Var.getParentActivity(), new vj1(zv1Var, r1, (byte) 5));
                            zv1Var.y0 = iqbVar3;
                            iqb[] iqbVarArr = {iqbVar3};
                            nu1 nu1Var = zv1Var.m1;
                            nu1Var.addView(iqbVar3, nu1Var.indexOfChild(zv1Var.A0) + 1, dve.c(-1.0f, -1));
                        }
                    }
                    return zv1Var.y0;
                }
                return null;
        }
    }
}
