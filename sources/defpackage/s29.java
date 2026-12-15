package defpackage;
public final class s29 implements Runnable {
    public final byte a;
    public final g39 b;
    public final int c;

    public s29(g39 g39Var, int i, byte b) {
        this.a = b;
        this.b = g39Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        g39 g39Var = this.b;
        switch (b) {
            case 0:
                g39Var.f.scrollBy(0, i);
                return;
            default:
                za zaVar = g39Var.f;
                if (zaVar != null) {
                    zaVar.setSpanCount(i);
                    return;
                }
                return;
        }
    }
}
