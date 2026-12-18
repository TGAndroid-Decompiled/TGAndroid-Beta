package defpackage;
public final class ub7 implements kx2 {
    public final byte a;
    public final lq b;
    public final im6 c;
    public final k57 d;

    public ub7(lq lqVar, im6 im6Var, k57 k57Var, byte b) {
        this.a = b;
        this.b = lqVar;
        this.c = im6Var;
        this.d = k57Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        k57 k57Var = this.d;
        im6 im6Var = this.c;
        lq lqVar = this.b;
        wb7 wb7Var = (wb7) obj;
        switch (b) {
            case 0:
                wb7Var.v(lqVar.b, (sb7) lqVar.c, im6Var, k57Var);
                return;
            default:
                wb7Var.t(lqVar.b, (sb7) lqVar.c, im6Var, k57Var);
                return;
        }
    }
}
