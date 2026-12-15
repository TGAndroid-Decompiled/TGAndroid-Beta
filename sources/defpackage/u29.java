package defpackage;
public final class u29 implements Runnable {
    public final byte a;
    public final i39 b;
    public final int c;

    public u29(i39 i39Var, int i, byte b) {
        this.a = b;
        this.b = i39Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        i39 i39Var = this.b;
        switch (b) {
            case 0:
                i39Var.f.scrollBy(0, i);
                return;
            default:
                za zaVar = i39Var.f;
                if (zaVar != null) {
                    zaVar.setSpanCount(i);
                    return;
                }
                return;
        }
    }
}
