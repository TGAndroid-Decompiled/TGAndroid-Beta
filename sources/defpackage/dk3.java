package defpackage;
public final class dk3 implements ubf {
    public final byte a;
    public final an3 b;

    public dk3(an3 an3Var, byte b) {
        this.a = b;
        this.b = an3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        an3 an3Var = this.b;
        switch (b) {
            case 0:
                an3Var.T1 = (Long) obj;
                an3Var.y5();
                return;
            default:
                an3Var.y4((osb) obj);
                return;
        }
    }
}
