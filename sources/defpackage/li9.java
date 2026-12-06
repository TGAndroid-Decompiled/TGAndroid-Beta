package defpackage;
public final class li9 implements Runnable {
    public final byte a;
    public final ni9 b;

    public li9(ni9 ni9Var, byte b) {
        this.a = b;
        this.b = ni9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ni9 ni9Var = this.b;
        switch (b) {
            case 0:
                int i = ni9Var.a;
                oi9 oi9Var = ni9Var.w;
                if (i == 0) {
                    oi9Var.dismiss();
                    return;
                } else {
                    oi9Var.onBackPressed();
                    return;
                }
            default:
                ul.G3(ni9Var.n.d);
                return;
        }
    }
}
