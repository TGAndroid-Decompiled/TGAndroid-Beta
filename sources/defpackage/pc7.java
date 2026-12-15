package defpackage;
public final class pc7 implements Runnable {
    public final byte a;
    public final ed7 b;

    public pc7(ed7 ed7Var, byte b) {
        this.a = b;
        this.b = ed7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ed7 ed7Var = this.b;
        switch (b) {
            case 0:
                ed7Var.l();
                return;
            case 1:
                ed7Var.getClass();
                eza.f(false);
                eza ezaVar = ed7Var.i0;
                if (ezaVar != null) {
                    ezaVar.b(ed7Var.F);
                }
                bm.f3(new pc7(ed7Var, (byte) 0));
                return;
            case 2:
                eza.f(false);
                eza ezaVar2 = ed7Var.i0;
                if (ezaVar2 != null) {
                    ezaVar2.b(ed7Var.F);
                }
                bm.f3(new pc7(ed7Var, (byte) 3));
                return;
            default:
                ed7Var.k();
                return;
        }
    }
}
