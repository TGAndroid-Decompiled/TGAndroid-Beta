package defpackage;
public final class b16 implements su2 {
    public final byte a;
    public final ug8 b;

    public b16(ug8 ug8Var, byte b) {
        this.a = b;
        this.b = ug8Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        ug8 ug8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                ug8Var.m0(num);
                return;
            default:
                ug8Var.l0(num);
                return;
        }
    }
}
