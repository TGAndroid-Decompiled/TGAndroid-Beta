package defpackage;
public final class u39 implements Runnable {
    public final byte a;
    public final i49 b;
    public final int c;

    public u39(i49 i49Var, int i, byte b) {
        this.a = b;
        this.b = i49Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        i49 i49Var = this.b;
        switch (b) {
            case 0:
                i49Var.f.scrollBy(0, i);
                return;
            default:
                xa xaVar = i49Var.f;
                if (xaVar != null) {
                    xaVar.setSpanCount(i);
                    return;
                }
                return;
        }
    }
}
