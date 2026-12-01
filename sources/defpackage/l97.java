package defpackage;
public final class l97 implements Runnable {
    public final byte a;
    public final aa7 b;

    public l97(aa7 aa7Var, byte b) {
        this.a = b;
        this.b = aa7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        aa7 aa7Var = this.b;
        switch (b) {
            case 0:
                aa7Var.l();
                return;
            case 1:
                aa7Var.getClass();
                kua.f(false);
                kua kuaVar = aa7Var.i0;
                if (kuaVar != null) {
                    kuaVar.b(aa7Var.F);
                }
                gl.d3(new l97(aa7Var, (byte) 0));
                return;
            case 2:
                kua.f(false);
                kua kuaVar2 = aa7Var.i0;
                if (kuaVar2 != null) {
                    kuaVar2.b(aa7Var.F);
                }
                gl.d3(new l97(aa7Var, (byte) 3));
                return;
            default:
                aa7Var.k();
                return;
        }
    }
}
