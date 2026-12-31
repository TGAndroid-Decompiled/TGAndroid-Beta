package defpackage;
public final class jk0 implements Runnable {
    public final byte a;
    public final int b;
    public final CharSequence c;
    public final tk0 d;

    public jk0(tk0 tk0Var, int i, CharSequence charSequence, byte b) {
        this.a = b;
        this.d = tk0Var;
        this.b = i;
        this.c = charSequence;
    }

    @Override
    public final void run() {
        byte b = this.a;
        CharSequence charSequence = this.c;
        int i = this.b;
        tk0 tk0Var = this.d;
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
                i3hVar2.a(i, charSequence);
                return;
            default:
                tk0Var.U(i, charSequence);
                return;
        }
    }
}
