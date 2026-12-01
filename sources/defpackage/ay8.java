package defpackage;
public final class ay8 implements Runnable {
    public final byte a;
    public final py8 b;
    public final int c;

    public ay8(py8 py8Var, int i, byte b) {
        this.a = b;
        this.b = py8Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        py8 py8Var = this.b;
        switch (b) {
            case 0:
                py8Var.f.scrollBy(0, i);
                return;
            default:
                va vaVar = py8Var.f;
                if (vaVar != null) {
                    vaVar.setSpanCount(i);
                    return;
                }
                return;
        }
    }
}
