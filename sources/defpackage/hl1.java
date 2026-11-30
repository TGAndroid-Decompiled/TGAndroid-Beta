package defpackage;
public final class hl1 implements fgc {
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
                if (oa6.e(65536) && frb.c()) {
                    frb frbVar = cv1Var.y0;
                    if (frbVar == null || frbVar.e) {
                        if (cv1Var.getParentActivity() != null && frb.c() && cv1Var.A0 != null && cv1Var.m1 != null) {
                            frb frbVar2 = cv1Var.y0;
                            if (frbVar2 != null) {
                                hl.C2(frbVar2);
                            }
                            frb frbVar3 = new frb(cv1Var.getParentActivity(), new lj1(cv1Var, r1, (byte) 4));
                            cv1Var.y0 = frbVar3;
                            frb[] frbVarArr = {frbVar3};
                            qt1 qt1Var = cv1Var.m1;
                            qt1Var.addView(frbVar3, qt1Var.indexOfChild(cv1Var.A0) + 1, rwe.c(-1.0f, -1));
                        }
                    }
                    return cv1Var.y0;
                }
                return null;
        }
    }
}
