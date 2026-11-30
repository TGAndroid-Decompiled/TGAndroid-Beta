package defpackage;
public final class qp9 {
    public final byte a;
    public final us8 b;

    public qp9(us8 us8Var, byte b) {
        this.a = b;
        this.b = us8Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        us8 us8Var = this.b;
        switch (b) {
            case 0:
                ((tr9) us8Var.b).i.post(new jr9(us8Var, exc, (byte) 0));
                return;
            default:
                ((tr9) us8Var.b).i.post(new jr9(us8Var, exc, (byte) 1));
                return;
        }
    }
}
