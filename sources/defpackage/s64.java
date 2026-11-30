package defpackage;
public final class s64 implements e96 {
    public final byte a;
    public final b74 b;

    public s64(b74 b74Var, byte b) {
        this.a = b;
        this.b = b74Var;
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        b74 b74Var = this.b;
        di8 di8Var = (di8) obj;
        switch (b) {
            case 2:
                di8Var.K(b74Var.P);
                return;
            default:
                di8Var.C(b74Var.R);
                return;
        }
    }
}
