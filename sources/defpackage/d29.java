package defpackage;
public final class d29 implements Runnable {
    public final byte a;
    public final q29 b;
    public final int c;

    public d29(q29 q29Var, int i, byte b) {
        this.a = b;
        this.b = q29Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        q29 q29Var = this.b;
        switch (b) {
            case 0:
                q29Var.f.scrollBy(0, i);
                return;
            default:
                xa xaVar = q29Var.f;
                if (xaVar != null) {
                    xaVar.setSpanCount(i);
                    return;
                }
                return;
        }
    }
}
