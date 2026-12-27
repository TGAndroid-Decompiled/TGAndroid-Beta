package defpackage;
public final class jd4 implements bl6 {
    public final byte a;
    public final td4 b;

    public jd4(td4 td4Var, byte b) {
        this.a = b;
        this.b = td4Var;
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        td4 td4Var = this.b;
        xw8 xw8Var = (xw8) obj;
        switch (b) {
            case 2:
                xw8Var.L(td4Var.P);
                return;
            default:
                xw8Var.D(td4Var.R);
                return;
        }
    }
}
