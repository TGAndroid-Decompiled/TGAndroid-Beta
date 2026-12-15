package defpackage;
public final class o29 implements Runnable {
    public final byte a;
    public final c39 b;
    public final int c;

    public o29(c39 c39Var, int i, byte b) {
        this.a = b;
        this.b = c39Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        c39 c39Var = this.b;
        switch (b) {
            case 0:
                c39Var.f.scrollBy(0, i);
                return;
            default:
                za zaVar = c39Var.f;
                if (zaVar != null) {
                    zaVar.setSpanCount(i);
                    return;
                }
                return;
        }
    }
}
