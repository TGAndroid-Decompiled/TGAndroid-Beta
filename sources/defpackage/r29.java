package defpackage;
public final class r29 implements Runnable {
    public final byte a;
    public final f39 b;
    public final int c;

    public r29(f39 f39Var, int i, byte b) {
        this.a = b;
        this.b = f39Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        f39 f39Var = this.b;
        switch (b) {
            case 0:
                f39Var.f.scrollBy(0, i);
                return;
            default:
                za zaVar = f39Var.f;
                if (zaVar != null) {
                    zaVar.setSpanCount(i);
                    return;
                }
                return;
        }
    }
}
