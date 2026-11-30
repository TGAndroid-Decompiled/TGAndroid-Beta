package defpackage;
public final class ax8 implements Runnable {
    public final byte a;
    public final px8 b;
    public final int c;

    public ax8(px8 px8Var, int i, byte b) {
        this.a = b;
        this.b = px8Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        px8 px8Var = this.b;
        switch (b) {
            case 0:
                px8Var.f.scrollBy(0, i);
                return;
            default:
                wa waVar = px8Var.f;
                if (waVar != null) {
                    waVar.setSpanCount(i);
                    return;
                }
                return;
        }
    }
}
