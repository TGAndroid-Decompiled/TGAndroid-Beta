package defpackage;
public final class pd8 implements d8f {
    public final byte a;
    public final bf8 b;

    public pd8(bf8 bf8Var, byte b) {
        this.a = b;
        this.b = bf8Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        bf8 bf8Var = this.b;
        switch (b) {
            case 0:
                bf8Var.getClass();
                bf8Var.o3 = ((Long) obj).longValue();
                vd8 vd8Var = bf8Var.F1;
                if (vd8Var != null) {
                    vd8Var.Q(true);
                    bf8Var.F1.Q2();
                }
                bf8Var.b0(true);
                return;
            default:
                ahd ahdVar = (ahd) obj;
                if (ahdVar == null) {
                    qkb qkbVar = bf8Var.n0;
                    if (qkbVar != null) {
                        qkbVar.n1 = false;
                        qkbVar.U();
                        return;
                    }
                    return;
                }
                bf8Var.m3 = ahdVar;
                gj7.w1(bf8Var.g2).I0().b(bf8Var.f1, ahdVar, new aa5(bf8Var, ahdVar, (byte) 23));
                return;
        }
    }
}
