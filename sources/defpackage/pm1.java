package defpackage;
public final class pm1 implements upc {
    public final byte a;
    public final zv1 b;

    public pm1(zv1 zv1Var, byte b) {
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
                if (nf6.e(65536) && wzb.c()) {
                    wzb wzbVar = zv1Var.z0;
                    if (wzbVar == null || wzbVar.e) {
                        if (zv1Var.getParentActivity() != null && wzb.c() && zv1Var.B0 != null && zv1Var.n1 != null) {
                            wzb wzbVar2 = zv1Var.z0;
                            if (wzbVar2 != null) {
                                bm.F2(wzbVar2);
                            }
                            wzb wzbVar3 = new wzb(zv1Var.getParentActivity(), new ek1(zv1Var, r1, (byte) 3));
                            zv1Var.z0 = wzbVar3;
                            wzb[] wzbVarArr = {wzbVar3};
                            nu1 nu1Var = zv1Var.n1;
                            nu1Var.addView(wzbVar3, nu1Var.indexOfChild(zv1Var.B0) + 1, o6f.c(-1.0f, -1));
                        }
                    }
                    return zv1Var.z0;
                }
                return null;
        }
    }
}
