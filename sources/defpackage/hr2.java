package defpackage;
public final class hr2 extends jr2 {
    public final byte f;
    public final lr2 h;

    public hr2(lr2 lr2Var, byte b) {
        super(lr2Var);
        this.f = b;
        this.h = lr2Var;
    }

    @Override
    public final Object a(int i) {
        byte b = this.f;
        lr2 lr2Var = this.h;
        switch (b) {
            case 0:
                return lr2Var.g(i);
            case 1:
                return new kr2(lr2Var, i);
            default:
                return lr2Var.l(i);
        }
    }
}
