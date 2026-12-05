package defpackage;
public final class g26 implements lv2 {
    public final byte a;
    public final ri8 b;

    public g26(ri8 ri8Var, byte b) {
        this.a = b;
        this.b = ri8Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        ri8 ri8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                ri8Var.o0(num);
                return;
            default:
                ri8Var.n0(num);
                return;
        }
    }
}
