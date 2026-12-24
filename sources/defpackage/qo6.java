package defpackage;
public final class qo6 implements Runnable {
    public final byte a;
    public final bp6 b;

    public qo6(bp6 bp6Var, byte b) {
        this.a = b;
        this.b = bp6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bp6 bp6Var = this.b;
        switch (b) {
            case 0:
                zo6 zo6Var = bp6Var.a;
                cp6 cp6Var = bp6Var.j0;
                zo6 zo6Var2 = bp6Var.b;
                if (zo6Var2 != null) {
                    if (cp6Var.d0) {
                        zo6Var.clearFocus();
                        zo6Var2.clearFocus();
                    } else if (zo6Var.length() != 0) {
                        zo6Var2.requestFocus();
                        if (!bp6Var.W) {
                            zo6Var2.setSelection(zo6Var2.length());
                        }
                        cp6Var.W1(zo6Var2);
                    } else {
                        zo6Var.requestFocus();
                        cp6Var.W1(zo6Var);
                    }
                }
                if (cp6Var.G == 0) {
                    bp6Var.s();
                    return;
                }
                return;
            case 1:
                bp6Var.postDelayed(new qo6(bp6Var, (byte) 2), 200L);
                return;
            case 2:
                bp6Var.h(null);
                return;
            case 3:
                bp6Var.j0.W1(bp6Var.b);
                return;
            case 4:
                bp6Var.O = true;
                bp6Var.h(null);
                return;
            default:
                bp6Var.t(true);
                return;
        }
    }
}
