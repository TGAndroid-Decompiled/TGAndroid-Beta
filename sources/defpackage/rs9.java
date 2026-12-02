package defpackage;
public final class rs9 {
    public final byte a;
    public final yc9 b;

    public rs9(yc9 yc9Var, byte b) {
        this.a = b;
        this.b = yc9Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        yc9 yc9Var = this.b;
        switch (b) {
            case 0:
                ((tu9) yc9Var.b).i.post(new ju9(yc9Var, exc, (byte) 0));
                return;
            default:
                ((tu9) yc9Var.b).i.post(new ju9(yc9Var, exc, (byte) 1));
                return;
        }
    }
}
