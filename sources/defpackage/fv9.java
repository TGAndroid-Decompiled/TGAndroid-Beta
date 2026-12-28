package defpackage;
public final class fv9 {
    public final byte a;
    public final p77 b;

    public fv9(p77 p77Var, byte b) {
        this.a = b;
        this.b = p77Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        p77 p77Var = this.b;
        switch (b) {
            case 0:
                ((ox9) p77Var.b).i.post(new ex9(p77Var, exc, (byte) 0));
                return;
            default:
                ((ox9) p77Var.b).i.post(new ex9(p77Var, exc, (byte) 1));
                return;
        }
    }
}
