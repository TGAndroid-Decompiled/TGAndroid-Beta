package defpackage;
public final class dv9 {
    public final byte a;
    public final dk9 b;

    public dv9(dk9 dk9Var, byte b) {
        this.a = b;
        this.b = dk9Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        dk9 dk9Var = this.b;
        switch (b) {
            case 0:
                ((fx9) dk9Var.b).i.post(new vw9(dk9Var, exc, (byte) 0));
                return;
            default:
                ((fx9) dk9Var.b).i.post(new vw9(dk9Var, exc, (byte) 1));
                return;
        }
    }
}
