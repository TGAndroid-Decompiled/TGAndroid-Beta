package defpackage;
public final class u17 implements tu2 {
    public final byte a;
    public final kq b;
    public final ic6 c;
    public final hv6 d;

    public u17(kq kqVar, ic6 ic6Var, hv6 hv6Var, byte b) {
        this.a = b;
        this.b = kqVar;
        this.c = ic6Var;
        this.d = hv6Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        hv6 hv6Var = this.d;
        ic6 ic6Var = this.c;
        kq kqVar = this.b;
        w17 w17Var = (w17) obj;
        switch (b) {
            case 0:
                w17Var.u(kqVar.b, (s17) kqVar.c, ic6Var, hv6Var);
                return;
            default:
                w17Var.s(kqVar.b, (s17) kqVar.c, ic6Var, hv6Var);
                return;
        }
    }
}
