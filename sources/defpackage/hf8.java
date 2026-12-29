package defpackage;
public final class hf8 implements ubf {
    public final byte a;
    public final tg8 b;

    public hf8(tg8 tg8Var, byte b) {
        this.a = b;
        this.b = tg8Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        tg8 tg8Var = this.b;
        switch (b) {
            case 0:
                tg8Var.getClass();
                tg8Var.o3 = ((Long) obj).longValue();
                nf8 nf8Var = tg8Var.F1;
                if (nf8Var != null) {
                    nf8Var.Q(true);
                    tg8Var.F1.Q2();
                }
                tg8Var.b0(true);
                return;
            default:
                ujd ujdVar = (ujd) obj;
                if (ujdVar == null) {
                    lmb lmbVar = tg8Var.n0;
                    if (lmbVar != null) {
                        lmbVar.n1 = false;
                        lmbVar.U();
                        return;
                    }
                    return;
                }
                tg8Var.m3 = ujdVar;
                mk7.w1(tg8Var.g2).I0().b(tg8Var.f1, ujdVar, new ca5(tg8Var, ujdVar, (byte) 22));
                return;
        }
    }
}
