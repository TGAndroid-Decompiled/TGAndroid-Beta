package defpackage;
public final class te8 implements Runnable {
    public final byte a;
    public final cf8 b;

    public te8(cf8 cf8Var, byte b) {
        this.a = b;
        this.b = cf8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cf8 cf8Var = this.b;
        switch (b) {
            case 0:
                hf8 hf8Var = cf8Var.x;
                df8 df8Var = hf8Var.r1;
                if (df8Var != null) {
                    smb smbVar = ((jmb) df8Var).d;
                    smbVar.Z0 = false;
                    smbVar.U();
                }
                hf8Var.W0(false);
                hf8Var.I2 = true;
                hf8Var.l0.E(true);
                return;
            case 1:
                hf8 hf8Var2 = cf8Var.x;
                hf8Var2.u3 = true;
                hf8Var2.setActive(false);
                return;
            case 2:
                hf8 hf8Var3 = cf8Var.x;
                hf8Var3.u3 = true;
                hf8Var3.setActive(false);
                return;
            default:
                ((jmb) cf8Var.x.r1).g(false);
                return;
        }
    }
}
