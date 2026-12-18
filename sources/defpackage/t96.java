package defpackage;
public final class t96 implements lx2 {
    public final byte a;
    public final sr8 b;

    public t96(sr8 sr8Var, byte b) {
        this.a = b;
        this.b = sr8Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        sr8 sr8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                sr8Var.g0(num);
                return;
            default:
                sr8Var.f0(num);
                return;
        }
    }
}
