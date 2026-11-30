package defpackage;
public final class uab implements Runnable {
    public final byte a;
    public final abb b;

    public uab(abb abbVar, byte b) {
        this.a = b;
        this.b = abbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        abb abbVar = this.b;
        switch (b) {
            case 0:
                abbVar.b();
                return;
            case 1:
                gl.d3(new uab(abbVar, (byte) 0));
                return;
            case 2:
                abbVar.dismiss();
                return;
            default:
                ak9 ak9Var = abbVar.I;
                if (ak9Var != null) {
                    ak9Var.a(null);
                    abbVar.I = null;
                }
                abbVar.dismiss();
                return;
        }
    }
}
