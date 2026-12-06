package defpackage;
public final class ca6 implements Runnable {
    public final byte a;
    public final ja6 b;

    public ca6(ja6 ja6Var, byte b) {
        this.a = b;
        this.b = ja6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ja6 ja6Var = this.b;
        switch (b) {
            case 0:
                q11.u(ja6Var.getParentActivity(), fg6.M0(2131745829, null));
                return;
            case 1:
                ja6Var.r.d.requestFocus();
                ul.G3(ja6Var.r.d);
                return;
            default:
                ja6Var.r.d.clearFocus();
                ul.v1(ja6Var.r.d);
                return;
        }
    }
}
