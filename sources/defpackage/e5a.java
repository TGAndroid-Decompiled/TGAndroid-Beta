package defpackage;
public final class e5a implements Runnable {
    public final byte a;
    public final l00 b;

    public e5a(l00 l00Var, byte b) {
        this.a = b;
        this.b = l00Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l00 l00Var = this.b;
        switch (b) {
            case 0:
                pm.J3(((h4a) l00Var.j2).h);
                return;
            default:
                l00Var.requestFocus();
                return;
        }
    }
}
