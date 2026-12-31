package defpackage;
public final class py8 implements Runnable {
    public final byte a;
    public final cz8 b;
    public final int c;

    public py8(cz8 cz8Var, int i, byte b) {
        this.a = b;
        this.b = cz8Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        cz8 cz8Var = this.b;
        switch (b) {
            case 0:
                cz8Var.f.scrollBy(0, i);
                return;
            default:
                za zaVar = cz8Var.f;
                if (zaVar != null) {
                    zaVar.setSpanCount(i);
                    return;
                }
                return;
        }
    }
}
