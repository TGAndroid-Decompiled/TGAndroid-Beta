package defpackage;
public final class rv8 implements Runnable {
    public final byte a;
    public final gw8 b;
    public final int c;

    public rv8(gw8 gw8Var, int i, byte b) {
        this.a = b;
        this.b = gw8Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        gw8 gw8Var = this.b;
        switch (b) {
            case 0:
                gw8Var.f.scrollBy(0, i);
                return;
            default:
                va vaVar = gw8Var.f;
                if (vaVar != null) {
                    vaVar.setSpanCount(i);
                    return;
                }
                return;
        }
    }
}
