package defpackage;
public final class m16 implements au2 {
    public final byte a;
    public final oh8 b;

    public m16(oh8 oh8Var, byte b) {
        this.a = b;
        this.b = oh8Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        oh8 oh8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                oh8Var.g0(num);
                return;
            default:
                oh8Var.f0(num);
                return;
        }
    }
}
