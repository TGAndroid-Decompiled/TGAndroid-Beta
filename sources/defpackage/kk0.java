package defpackage;
public final class kk0 implements Runnable {
    public final byte a;
    public final tk0 b;

    public kk0(tk0 tk0Var, byte b) {
        this.a = b;
        this.b = tk0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tk0 tk0Var = this.b;
        switch (b) {
            case 0:
                el0 el0Var = tk0Var.p0;
                i3h i3hVar = el0Var.c;
                i3h i3hVar2 = i3hVar;
                if (i3hVar == null) {
                    ?? obj = new Object();
                    el0Var.c = obj;
                    i3hVar2 = obj;
                }
                i3hVar2.b();
                return;
            default:
                tk0Var.p0.u = false;
                return;
        }
    }
}
