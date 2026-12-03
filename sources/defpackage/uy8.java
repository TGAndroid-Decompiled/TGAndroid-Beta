package defpackage;
public final class uy8 implements Runnable {
    public final byte a;
    public final jz8 b;
    public final int c;

    public uy8(jz8 jz8Var, int i, byte b) {
        this.a = b;
        this.b = jz8Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        jz8 jz8Var = this.b;
        switch (b) {
            case 0:
                jz8Var.f.scrollBy(0, i);
                return;
            default:
                wa waVar = jz8Var.f;
                if (waVar != null) {
                    waVar.setSpanCount(i);
                    return;
                }
                return;
        }
    }
}
