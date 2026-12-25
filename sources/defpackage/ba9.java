package defpackage;
public final class ba9 implements Runnable {
    public final byte a;
    public final pa9 b;
    public final int c;

    public ba9(pa9 pa9Var, int i, byte b) {
        this.a = b;
        this.b = pa9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        pa9 pa9Var = this.b;
        switch (b) {
            case 0:
                pa9Var.f.scrollBy(0, i);
                return;
            default:
                za zaVar = pa9Var.f;
                if (zaVar != null) {
                    zaVar.setSpanCount(i);
                    return;
                }
                return;
        }
    }
}
