package defpackage;
public final class mi3 implements yjf {
    public final byte a;
    public final jl3 b;

    public mi3(jl3 jl3Var, byte b) {
        this.a = b;
        this.b = jl3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        jl3 jl3Var = this.b;
        switch (b) {
            case 0:
                jl3Var.T1 = (Long) obj;
                jl3Var.A5();
                return;
            default:
                jl3Var.y4((elb) obj);
                return;
        }
    }
}
