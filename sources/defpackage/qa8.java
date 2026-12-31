package defpackage;
public final class qa8 implements yjf {
    public final byte a;
    public final xb8 b;

    public qa8(xb8 xb8Var, byte b) {
        this.a = b;
        this.b = xb8Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        xb8 xb8Var = this.b;
        switch (b) {
            case 0:
                xb8Var.getClass();
                xb8Var.o3 = ((Long) obj).longValue();
                wa8 wa8Var = xb8Var.F1;
                if (wa8Var != null) {
                    wa8Var.R(true);
                    xb8Var.F1.S2();
                }
                xb8Var.b0(true);
                return;
            default:
                osd osdVar = (osd) obj;
                if (osdVar == null) {
                    efb efbVar = xb8Var.n0;
                    if (efbVar != null) {
                        efbVar.n1 = false;
                        efbVar.U();
                        return;
                    }
                    return;
                }
                xb8Var.m3 = osdVar;
                gg7.w1(xb8Var.g2).I0().G(xb8Var.f1, osdVar, new i75(xb8Var, osdVar, (byte) 22));
                return;
        }
    }
}
