package defpackage;
public final class k97 implements Runnable {
    public final byte a;
    public final z97 b;

    public k97(z97 z97Var, byte b) {
        this.a = b;
        this.b = z97Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z97 z97Var = this.b;
        switch (b) {
            case 0:
                z97Var.l();
                return;
            case 1:
                z97Var.getClass();
                hua.f(false);
                hua huaVar = z97Var.i0;
                if (huaVar != null) {
                    huaVar.b(z97Var.F);
                }
                gl.d3(new k97(z97Var, (byte) 0));
                return;
            case 2:
                hua.f(false);
                hua huaVar2 = z97Var.i0;
                if (huaVar2 != null) {
                    huaVar2.b(z97Var.F);
                }
                gl.d3(new k97(z97Var, (byte) 3));
                return;
            default:
                z97Var.k();
                return;
        }
    }
}
