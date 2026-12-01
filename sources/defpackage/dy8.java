package defpackage;
public final class dy8 implements Runnable {
    public final byte a;
    public final sy8 b;
    public final int c;

    public dy8(sy8 sy8Var, int i, byte b) {
        this.a = b;
        this.b = sy8Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        sy8 sy8Var = this.b;
        switch (b) {
            case 0:
                sy8Var.f.scrollBy(0, i);
                return;
            default:
                va vaVar = sy8Var.f;
                if (vaVar != null) {
                    vaVar.setSpanCount(i);
                    return;
                }
                return;
        }
    }
}
