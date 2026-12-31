package defpackage;
public final class dm1 implements qjf {
    public final byte a;
    public final wu1 b;

    public dm1(wu1 wu1Var, byte b) {
        this.a = b;
        this.b = wu1Var;
    }

    @Override
    public final Object run() {
        byte b = this.a;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                return wu1Var.getSimpleMenuOverlay();
            default:
                if (a3i.e(65536) && jue.c()) {
                    jue jueVar = wu1Var.C0;
                    if (jueVar == null || jueVar.e) {
                        if (wu1Var.getParentActivity() != null && jue.c() && wu1Var.E0 != null && wu1Var.q1 != null) {
                            jue jueVar2 = wu1Var.C0;
                            if (jueVar2 != null) {
                                pm.F2(jueVar2);
                            }
                            jue jueVar3 = new jue(wu1Var.getParentActivity(), new xi1(wu1Var, r1, (byte) 5));
                            wu1Var.C0 = jueVar3;
                            jue[] jueVarArr = {jueVar3};
                            st1 st1Var = wu1Var.q1;
                            st1Var.addView(jueVar3, st1Var.indexOfChild(wu1Var.E0) + 1, g2i.c(-1.0f, -1));
                        }
                    }
                    return wu1Var.C0;
                }
                return null;
        }
    }
}
