package defpackage;
public final class ll7 implements Runnable {
    public final byte a;
    public final nl7 b;

    public ll7(nl7 nl7Var, byte b) {
        this.a = b;
        this.b = nl7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nl7 nl7Var = this.b;
        switch (b) {
            case 0:
                nl7Var.z();
                return;
            case 1:
                nl7Var.a();
                return;
            default:
                nl7Var.o(true);
                return;
        }
    }
}
