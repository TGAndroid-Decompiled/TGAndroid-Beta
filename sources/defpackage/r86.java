package defpackage;
public final class r86 implements Runnable {
    public final byte a;
    public final s86 b;
    public final w86 c;

    public r86(s86 s86Var, w86 w86Var, byte b) {
        this.a = b;
        this.b = s86Var;
        this.c = w86Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w86 w86Var = this.c;
        s86 s86Var = this.b;
        switch (b) {
            case 0:
                s86Var.l(w86Var, false);
                return;
            default:
                s86Var.l(w86Var, false);
                return;
        }
    }
}
