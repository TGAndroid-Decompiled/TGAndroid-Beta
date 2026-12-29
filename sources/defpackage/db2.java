package defpackage;
public final class db2 implements Runnable {
    public final byte a;
    public final ob2 b;

    public db2(ob2 ob2Var, byte b) {
        this.a = b;
        this.b = ob2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ob2 ob2Var = this.b;
        switch (b) {
            case 0:
                ob2Var.g0 = true;
                ob2Var.q0();
                return;
            case 1:
                ob2Var.b0 = ob2Var.getMessagesController().O0(Long.valueOf(ob2Var.d0));
                ob2Var.n0();
                return;
            case 2:
                ob2Var.p0(false);
                return;
            case 3:
                ob2Var.g0 = true;
                if (ob2Var.b.length() > 0) {
                    ob2Var.k0(ob2Var.b.getText().toString());
                }
                ob2Var.q0();
                return;
            case 4:
                ob2Var.n0();
                return;
            default:
                ob2Var.p0(true);
                return;
        }
    }
}
