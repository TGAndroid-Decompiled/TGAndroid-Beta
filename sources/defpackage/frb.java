package defpackage;
public final class frb implements Runnable {
    public final byte a;
    public final mrb b;

    public frb(mrb mrbVar, byte b) {
        this.a = b;
        this.b = mrbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mrb mrbVar = this.b;
        switch (b) {
            case 0:
                mrbVar.b();
                return;
            case 1:
                cn.g3(new frb(mrbVar, (byte) 0));
                return;
            case 2:
                mrbVar.dismiss();
                return;
            default:
                yw9 yw9Var = mrbVar.L;
                if (yw9Var != null) {
                    yw9Var.a(null);
                    mrbVar.L = null;
                }
                mrbVar.dismiss();
                return;
        }
    }
}
