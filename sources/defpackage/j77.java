package defpackage;
public final class j77 implements ov2 {
    public final byte a;
    public final wq b;
    public final ih6 c;
    public final y07 d;

    public j77(wq wqVar, ih6 ih6Var, y07 y07Var, byte b) {
        this.a = b;
        this.b = wqVar;
        this.c = ih6Var;
        this.d = y07Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        y07 y07Var = this.d;
        ih6 ih6Var = this.c;
        wq wqVar = this.b;
        l77 l77Var = (l77) obj;
        switch (b) {
            case 0:
                l77Var.u(wqVar.b, (h77) wqVar.c, ih6Var, y07Var);
                return;
            default:
                l77Var.s(wqVar.b, (h77) wqVar.c, ih6Var, y07Var);
                return;
        }
    }
}
