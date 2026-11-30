package defpackage;
public final class hl1 implements yec {
    public final byte a;
    public final cv1 b;

    public hl1(cv1 cv1Var, byte b) {
        this.a = b;
        this.b = cv1Var;
    }

    @Override
    public final Object run() {
        byte b = this.a;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                return cv1Var.getSimpleMenuOverlay();
            default:
                if (l96.e(65536) && xpb.c()) {
                    xpb xpbVar = cv1Var.y0;
                    if (xpbVar == null || xpbVar.e) {
                        if (cv1Var.getParentActivity() != null && xpb.c() && cv1Var.A0 != null && cv1Var.m1 != null) {
                            xpb xpbVar2 = cv1Var.y0;
                            if (xpbVar2 != null) {
                                gl.C2(xpbVar2);
                            }
                            xpb xpbVar3 = new xpb(cv1Var.getParentActivity(), new lj1(cv1Var, r1, (byte) 4));
                            cv1Var.y0 = xpbVar3;
                            xpb[] xpbVarArr = {xpbVar3};
                            qt1 qt1Var = cv1Var.m1;
                            qt1Var.addView(xpbVar3, qt1Var.indexOfChild(cv1Var.A0) + 1, que.c(-1.0f, -1));
                        }
                    }
                    return cv1Var.y0;
                }
                return null;
        }
    }
}
