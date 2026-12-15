package defpackage;
public final class m46 implements fw2 {
    public final byte a;
    public final yk8 b;

    public m46(yk8 yk8Var, byte b) {
        this.a = b;
        this.b = yk8Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        yk8 yk8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                yk8Var.g0(num);
                return;
            default:
                yk8Var.f0(num);
                return;
        }
    }
}
