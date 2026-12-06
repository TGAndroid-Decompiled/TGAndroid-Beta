package defpackage;
public final class c15 implements Runnable {
    public final byte a;
    public final w15 b;
    public final mkc c;

    public c15(w15 w15Var, mkc mkcVar, byte b) {
        this.a = b;
        this.b = w15Var;
        this.c = mkcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mkc mkcVar = this.c;
        w15 w15Var = this.b;
        switch (b) {
            case 0:
                if (mkcVar != null) {
                    mkcVar.a(Boolean.FALSE);
                }
                w15Var.dismiss();
                return;
            case 1:
                if (mkcVar != null) {
                    mkcVar.a(Boolean.FALSE);
                }
                w15Var.dismiss();
                return;
            default:
                if (mkcVar != null) {
                    mkcVar.a(Boolean.FALSE);
                }
                w15Var.dismiss();
                return;
        }
    }
}
