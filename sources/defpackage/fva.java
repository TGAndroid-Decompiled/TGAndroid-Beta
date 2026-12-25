package defpackage;
public final class fva implements Runnable {
    public final byte a;
    public final jwa b;

    public fva(jwa jwaVar, byte b) {
        this.a = b;
        this.b = jwaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jwa jwaVar = this.b;
        switch (b) {
            case 0:
                jwaVar.u2 = true;
                mz4 mz4Var = jwaVar.s2;
                mz4Var.r.setText("");
                cn.I3(mz4Var.r);
                return;
            default:
                sy6 sy6Var = new sy6((byte) 23);
                if (jwaVar.d) {
                    mz4 mz4Var2 = jwaVar.s2;
                    if (mz4Var2 != null) {
                        cn.x1(mz4Var2.r);
                    }
                    cn.h3(sy6Var, 300L);
                    return;
                }
                sy6Var.run();
                return;
        }
    }
}
