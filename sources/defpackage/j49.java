package defpackage;
public final class j49 implements Runnable {
    public final byte a;
    public final x49 b;
    public final int c;

    public j49(x49 x49Var, int i, byte b) {
        this.a = b;
        this.b = x49Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        x49 x49Var = this.b;
        switch (b) {
            case 0:
                x49Var.f.scrollBy(0, i);
                return;
            default:
                za zaVar = x49Var.f;
                if (zaVar != null) {
                    zaVar.setSpanCount(i);
                    return;
                }
                return;
        }
    }
}
