package defpackage;
public final class ta6 implements gy2 {
    public final byte a;
    public final bt8 b;

    public ta6(bt8 bt8Var, byte b) {
        this.a = b;
        this.b = bt8Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        bt8 bt8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                bt8Var.h0(num);
                return;
            default:
                bt8Var.g0(num);
                return;
        }
    }
}
