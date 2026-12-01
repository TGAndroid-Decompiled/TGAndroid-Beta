package defpackage;
public final class c16 implements su2 {
    public final byte a;
    public final tg8 b;

    public c16(tg8 tg8Var, byte b) {
        this.a = b;
        this.b = tg8Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        tg8 tg8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                tg8Var.n0(num);
                return;
            default:
                tg8Var.m0(num);
                return;
        }
    }
}
