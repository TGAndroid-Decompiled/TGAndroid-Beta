package defpackage;
public final class o36 implements tv2 {
    public final byte a;
    public final vj8 b;

    public o36(vj8 vj8Var, byte b) {
        this.a = b;
        this.b = vj8Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        vj8 vj8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                vj8Var.g0(num);
                return;
            default:
                vj8Var.f0(num);
                return;
        }
    }
}
