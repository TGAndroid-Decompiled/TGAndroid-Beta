package defpackage;
public final class ey8 implements Runnable {
    public final byte a;
    public final ty8 b;
    public final int c;

    public ey8(ty8 ty8Var, int i, byte b) {
        this.a = b;
        this.b = ty8Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ty8 ty8Var = this.b;
        switch (b) {
            case 0:
                ty8Var.f.scrollBy(0, i);
                return;
            default:
                va vaVar = ty8Var.f;
                if (vaVar != null) {
                    vaVar.setSpanCount(i);
                    return;
                }
                return;
        }
    }
}
