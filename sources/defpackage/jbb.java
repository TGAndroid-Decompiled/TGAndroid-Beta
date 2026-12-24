package defpackage;
public final class jbb implements Runnable {
    public final byte a;
    public final meb b;
    public final m75 c;

    public jbb(meb mebVar, m75 m75Var, byte b) {
        this.a = b;
        this.b = mebVar;
        this.c = m75Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m75 m75Var = this.c;
        meb mebVar = this.b;
        switch (b) {
            case 0:
                if (m75Var != null) {
                    m75Var.dismiss();
                    mebVar.P0 = true;
                }
                mebVar.dismiss();
                return;
            default:
                if (m75Var != null) {
                    m75Var.dismiss();
                    mebVar.P0 = true;
                }
                mebVar.dismiss();
                return;
        }
    }
}
