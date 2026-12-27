package defpackage;
public final class sl8 implements qhe {
    public final byte a;
    public final fn8 b;

    public sl8(fn8 fn8Var, byte b) {
        this.a = b;
        this.b = fn8Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        fn8 fn8Var = this.b;
        switch (b) {
            case 0:
                fn8Var.getClass();
                fn8Var.o3 = ((Long) obj).longValue();
                yl8 yl8Var = fn8Var.F1;
                if (yl8Var != null) {
                    yl8Var.R(true);
                    fn8Var.F1.Q2();
                }
                fn8Var.b0(true);
                return;
            default:
                opc opcVar = (opc) obj;
                if (opcVar == null) {
                    ewb ewbVar = fn8Var.n0;
                    if (ewbVar != null) {
                        ewbVar.n1 = false;
                        ewbVar.U();
                        return;
                    }
                    return;
                }
                fn8Var.m3 = opcVar;
                kq7.w1(fn8Var.g2).I0().b(fn8Var.f1, opcVar, new ee5(fn8Var, opcVar, (byte) 23));
                return;
        }
    }
}
