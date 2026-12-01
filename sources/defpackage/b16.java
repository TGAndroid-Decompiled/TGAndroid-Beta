package defpackage;
public final class b16 implements su2 {
    public final byte a;
    public final qg8 b;

    public b16(qg8 qg8Var, byte b) {
        this.a = b;
        this.b = qg8Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        qg8 qg8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                qg8Var.m0(num);
                return;
            default:
                qg8Var.l0(num);
                return;
        }
    }
}
