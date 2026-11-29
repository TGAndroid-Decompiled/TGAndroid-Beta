package defpackage;
public final class la2 implements Runnable {
    public final byte a;
    public final ya2 b;

    public la2(ya2 ya2Var, byte b) {
        this.a = b;
        this.b = ya2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ya2 ya2Var = this.b;
        switch (b) {
            case 0:
                ya2Var.d0 = true;
                ya2Var.h0();
                return;
            case 1:
                ya2Var.Y = ya2Var.getMessagesController().N0(Long.valueOf(ya2Var.a0));
                ya2Var.e0();
                return;
            case 2:
                ya2Var.g0(false);
                return;
            case 3:
                ya2Var.d0 = true;
                if (ya2Var.b.length() > 0) {
                    ya2Var.c0(ya2Var.b.getText().toString());
                }
                ya2Var.h0();
                return;
            case 4:
                ya2Var.e0();
                return;
            default:
                ya2Var.g0(true);
                return;
        }
    }
}
