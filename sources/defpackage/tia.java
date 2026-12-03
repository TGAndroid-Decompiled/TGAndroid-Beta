package defpackage;
public final class tia implements Runnable {
    public final byte a;
    public final yja b;

    public tia(yja yjaVar, byte b) {
        this.a = b;
        this.b = yjaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yja yjaVar = this.b;
        switch (b) {
            case 0:
                yjaVar.r2 = true;
                it4 it4Var = yjaVar.p2;
                it4Var.r.setText("");
                ol.F3(it4Var.r);
                return;
            default:
                qk6 qk6Var = new qk6((byte) 24);
                if (yjaVar.d) {
                    it4 it4Var2 = yjaVar.p2;
                    if (it4Var2 != null) {
                        ol.u1(it4Var2.r);
                    }
                    ol.e3(qk6Var, 300L);
                    return;
                }
                qk6Var.run();
                return;
        }
    }
}
