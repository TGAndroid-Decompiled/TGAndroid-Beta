package defpackage;
public final class l26 implements pv2 {
    public final byte a;
    public final zi8 b;

    public l26(zi8 zi8Var, byte b) {
        this.a = b;
        this.b = zi8Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        zi8 zi8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                zi8Var.g0(num);
                return;
            default:
                zi8Var.f0(num);
                return;
        }
    }
}
