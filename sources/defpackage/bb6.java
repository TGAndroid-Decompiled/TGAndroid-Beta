package defpackage;
public final class bb6 implements oy2 {
    public final byte a;
    public final ft8 b;

    public bb6(ft8 ft8Var, byte b) {
        this.a = b;
        this.b = ft8Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        ft8 ft8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                ft8Var.g0(num);
                return;
            default:
                ft8Var.f0(num);
                return;
        }
    }
}
