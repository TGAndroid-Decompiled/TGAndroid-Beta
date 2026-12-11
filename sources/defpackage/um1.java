package defpackage;
public final class um1 implements pkc {
    public final byte a;
    public final hw1 b;

    public um1(hw1 hw1Var, byte b) {
        this.a = b;
        this.b = hw1Var;
    }

    @Override
    public final Object run() {
        byte b = this.a;
        hw1 hw1Var = this.b;
        switch (b) {
            case 0:
                return hw1Var.getSimpleMenuOverlay();
            default:
                if (ae6.e(65536) && rvb.c()) {
                    rvb rvbVar = hw1Var.y0;
                    if (rvbVar == null || rvbVar.e) {
                        if (hw1Var.getParentActivity() != null && rvb.c() && hw1Var.A0 != null && hw1Var.m1 != null) {
                            rvb rvbVar2 = hw1Var.y0;
                            if (rvbVar2 != null) {
                                am.E2(rvbVar2);
                            }
                            rvb rvbVar3 = new rvb(hw1Var.getParentActivity(), new ek1(hw1Var, r1, (byte) 5));
                            hw1Var.y0 = rvbVar3;
                            rvb[] rvbVarArr = {rvbVar3};
                            vu1 vu1Var = hw1Var.m1;
                            vu1Var.addView(rvbVar3, vu1Var.indexOfChild(hw1Var.A0) + 1, b1f.c(-1.0f, -1));
                        }
                    }
                    return hw1Var.y0;
                }
                return null;
        }
    }
}
