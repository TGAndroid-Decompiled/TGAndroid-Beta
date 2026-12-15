package defpackage;
public final class ew9 {
    public final byte a;
    public final r89 b;

    public ew9(r89 r89Var, byte b) {
        this.a = b;
        this.b = r89Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        r89 r89Var = this.b;
        switch (b) {
            case 0:
                ((fy9) r89Var.b).i.post(new vx9(r89Var, exc, (byte) 0));
                return;
            default:
                ((fy9) r89Var.b).i.post(new vx9(r89Var, exc, (byte) 1));
                return;
        }
    }
}
