package defpackage;
public final class d09 implements Runnable {
    public final byte a;
    public final s09 b;
    public final int c;

    public d09(s09 s09Var, int i, byte b) {
        this.a = b;
        this.b = s09Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        s09 s09Var = this.b;
        switch (b) {
            case 0:
                s09Var.f.scrollBy(0, i);
                return;
            default:
                wa waVar = s09Var.f;
                if (waVar != null) {
                    waVar.setSpanCount(i);
                    return;
                }
                return;
        }
    }
}
