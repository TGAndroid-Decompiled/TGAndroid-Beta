package defpackage;
public final class ck3 implements d8f {
    public final byte a;
    public final zm3 b;

    public ck3(zm3 zm3Var, byte b) {
        this.a = b;
        this.b = zm3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        zm3 zm3Var = this.b;
        switch (b) {
            case 0:
                zm3Var.T1 = (Long) obj;
                zm3Var.y5();
                return;
            default:
                zm3Var.y4((gqb) obj);
                return;
        }
    }
}
