package defpackage;
public final class gib implements Runnable {
    public final byte a;
    public final mib b;

    public gib(mib mibVar, byte b) {
        this.a = b;
        this.b = mibVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mib mibVar = this.b;
        switch (b) {
            case 0:
                mibVar.b();
                return;
            case 1:
                bm.f3(new gib(mibVar, (byte) 0));
                return;
            case 2:
                mibVar.dismiss();
                return;
            default:
                hp9 hp9Var = mibVar.I;
                if (hp9Var != null) {
                    hp9Var.a(null);
                    mibVar.I = null;
                }
                mibVar.dismiss();
                return;
        }
    }
}
