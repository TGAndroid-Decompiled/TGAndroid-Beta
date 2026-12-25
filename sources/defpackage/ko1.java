package defpackage;
public final class ko1 implements uwc {
    public final byte a;
    public final wx1 b;

    public ko1(wx1 wx1Var, byte b) {
        this.a = b;
        this.b = wx1Var;
    }

    @Override
    public final Object run() {
        byte b = this.a;
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                return wx1Var.getSimpleMenuOverlay();
            default:
                if (ml6.e(65536) && m6c.c()) {
                    m6c m6cVar = wx1Var.C0;
                    if (m6cVar == null || m6cVar.e) {
                        if (wx1Var.getParentActivity() != null && m6c.c() && wx1Var.E0 != null && wx1Var.q1 != null) {
                            m6c m6cVar2 = wx1Var.C0;
                            if (m6cVar2 != null) {
                                cn.F2(m6cVar2);
                            }
                            m6c m6cVar3 = new m6c(wx1Var.getParentActivity(), new bl1(wx1Var, r1, (byte) 5));
                            wx1Var.C0 = m6cVar3;
                            m6c[] m6cVarArr = {m6cVar3};
                            jw1 jw1Var = wx1Var.q1;
                            jw1Var.addView(m6cVar3, jw1Var.indexOfChild(wx1Var.E0) + 1, eff.c(-1.0f, -1));
                        }
                    }
                    return wx1Var.C0;
                }
                return null;
        }
    }
}
