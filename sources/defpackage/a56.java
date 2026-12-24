package defpackage;
public final class a56 implements dw2 {
    public final byte a;
    public final sm8 b;

    public a56(sm8 sm8Var, byte b) {
        this.a = b;
        this.b = sm8Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        sm8 sm8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                sm8Var.h0(num);
                return;
            default:
                sm8Var.g0(num);
                return;
        }
    }
}
