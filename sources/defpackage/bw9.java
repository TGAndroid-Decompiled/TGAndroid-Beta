package defpackage;
public final class bw9 {
    public final byte a;
    public final o89 b;

    public bw9(o89 o89Var, byte b) {
        this.a = b;
        this.b = o89Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        o89 o89Var = this.b;
        switch (b) {
            case 0:
                ((cy9) o89Var.b).i.post(new sx9(o89Var, exc, (byte) 0));
                return;
            default:
                ((cy9) o89Var.b).i.post(new sx9(o89Var, exc, (byte) 1));
                return;
        }
    }
}
