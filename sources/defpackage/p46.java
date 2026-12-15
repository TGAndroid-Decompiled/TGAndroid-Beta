package defpackage;
public final class p46 implements fw2 {
    public final byte a;
    public final bl8 b;

    public p46(bl8 bl8Var, byte b) {
        this.a = b;
        this.b = bl8Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        bl8 bl8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                bl8Var.g0(num);
                return;
            default:
                bl8Var.f0(num);
                return;
        }
    }
}
