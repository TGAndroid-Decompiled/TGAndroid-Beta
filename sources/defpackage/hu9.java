package defpackage;
public final class hu9 {
    public final byte a;
    public final sg9 b;

    public hu9(sg9 sg9Var, byte b) {
        this.a = b;
        this.b = sg9Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        sg9 sg9Var = this.b;
        switch (b) {
            case 0:
                ((jw9) sg9Var.b).i.post(new zv9(sg9Var, exc, (byte) 0));
                return;
            default:
                ((jw9) sg9Var.b).i.post(new zv9(sg9Var, exc, (byte) 1));
                return;
        }
    }
}
