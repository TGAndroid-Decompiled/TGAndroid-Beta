package defpackage;
public final class e06 implements yt2 {
    public final byte a;
    public final pf8 b;

    public e06(pf8 pf8Var, byte b) {
        this.a = b;
        this.b = pf8Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        pf8 pf8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                pf8Var.m0(num);
                return;
            default:
                pf8Var.l0(num);
                return;
        }
    }
}
