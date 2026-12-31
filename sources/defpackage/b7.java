package defpackage;
public final class b7 implements Runnable {
    public final byte a;
    public final t7 b;
    public final int c;

    public b7(t7 t7Var, int i, byte b) {
        this.a = b;
        this.b = t7Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        t7 t7Var = this.b;
        switch (b) {
            case 0:
                if (t7Var.b.getSwipeBack() != null) {
                    t7Var.b.getSwipeBack().e(i);
                    return;
                }
                return;
            default:
                if (t7Var.b.getSwipeBack() != null) {
                    t7Var.b.getSwipeBack().e(i);
                    return;
                }
                return;
        }
    }
}
