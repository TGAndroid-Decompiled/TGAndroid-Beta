package defpackage;
public final class gdb implements Runnable {
    public final byte a;
    public final mdb b;

    public gdb(mdb mdbVar, byte b) {
        this.a = b;
        this.b = mdbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mdb mdbVar = this.b;
        switch (b) {
            case 0:
                mdbVar.b();
                return;
            case 1:
                gl.d3(new gdb(mdbVar, (byte) 0));
                return;
            case 2:
                mdbVar.dismiss();
                return;
            default:
                lm9 lm9Var = mdbVar.I;
                if (lm9Var != null) {
                    lm9Var.a(null);
                    mdbVar.I = null;
                }
                mdbVar.dismiss();
                return;
        }
    }
}
