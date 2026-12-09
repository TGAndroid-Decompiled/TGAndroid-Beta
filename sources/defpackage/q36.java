package defpackage;
public final class q36 implements vv2 {
    public final byte a;
    public final ek8 b;

    public q36(ek8 ek8Var, byte b) {
        this.a = b;
        this.b = ek8Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        ek8 ek8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                ek8Var.g0(num);
                return;
            default:
                ek8Var.f0(num);
                return;
        }
    }
}
