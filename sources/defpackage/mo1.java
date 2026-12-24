package defpackage;
public final class mo1 implements cyc {
    public final byte a;
    public final yx1 b;

    public mo1(yx1 yx1Var, byte b) {
        this.a = b;
        this.b = yx1Var;
    }

    @Override
    public final Object run() {
        byte b = this.a;
        yx1 yx1Var = this.b;
        switch (b) {
            case 0:
                return yx1Var.getSimpleMenuOverlay();
            default:
                if (ol6.e(65536) && t7c.c()) {
                    t7c t7cVar = yx1Var.C0;
                    if (t7cVar == null || t7cVar.e) {
                        if (yx1Var.getParentActivity() != null && t7c.c() && yx1Var.E0 != null && yx1Var.q1 != null) {
                            t7c t7cVar2 = yx1Var.C0;
                            if (t7cVar2 != null) {
                                cn.F2(t7cVar2);
                            }
                            t7c t7cVar3 = new t7c(yx1Var.getParentActivity(), new dl1(yx1Var, r1, (byte) 5));
                            yx1Var.C0 = t7cVar3;
                            t7c[] t7cVarArr = {t7cVar3};
                            lw1 lw1Var = yx1Var.q1;
                            lw1Var.addView(t7cVar3, lw1Var.indexOfChild(yx1Var.E0) + 1, mgf.c(-1.0f, -1));
                        }
                    }
                    return yx1Var.C0;
                }
                return null;
        }
    }
}
