package defpackage;
public final class en1 implements Runnable {
    public final byte a;
    public final vz9 b;

    public en1(vz9 vz9Var, byte b) {
        this.a = b;
        this.b = vz9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vz9 vz9Var = this.b;
        switch (b) {
            case 0:
                if (!vz9Var.N) {
                    vz9Var.N = true;
                    vz9Var.a(new en1(vz9Var, (byte) 2), false);
                    vz9Var.s.invalidate();
                    return;
                }
                return;
            case 1:
                vz9Var.dismiss();
                return;
            case 2:
                vz9Var.getClass();
                ol.d3(new en1(vz9Var, (byte) 4));
                return;
            case 3:
                ol.d3(new en1(vz9Var, (byte) 5));
                return;
            case 4:
                vz9Var.c();
                return;
            default:
                vz9Var.b();
                return;
        }
    }
}
