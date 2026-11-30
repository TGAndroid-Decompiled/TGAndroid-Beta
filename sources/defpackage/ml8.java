package defpackage;
public final class ml8 implements Runnable {
    public final byte a;
    public final ul8 b;

    public ml8(ul8 ul8Var, boolean z) {
        this.a = (byte) 0;
        this.b = ul8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ul8 ul8Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new ml8(ul8Var, (byte) 3));
                fc2 fc2Var = ul8Var.M;
                if (fc2Var != null) {
                    fc2Var.setVisibility(0);
                    fc2 fc2Var2 = ul8Var.M;
                    fc2Var2.d6 = null;
                    fc2Var2.invalidate();
                }
                vt1 vt1Var = ul8Var.f0;
                if (vt1Var != null) {
                    hl.d3(vt1Var);
                    ul8Var.f0 = null;
                    return;
                }
                return;
            case 1:
                ul8Var.b(false);
                return;
            case 2:
                ul8Var.b(false);
                return;
            default:
                ul8Var.c();
                return;
        }
    }

    public ml8(ul8 ul8Var, byte b) {
        this.a = b;
        this.b = ul8Var;
    }
}
