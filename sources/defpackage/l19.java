package defpackage;
public final class l19 implements Runnable {
    public final byte a;
    public final z19 b;
    public final int c;

    public l19(z19 z19Var, int i, byte b) {
        this.a = b;
        this.b = z19Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        z19 z19Var = this.b;
        switch (b) {
            case 0:
                z19Var.f.scrollBy(0, i);
                return;
            default:
                ya yaVar = z19Var.f;
                if (yaVar != null) {
                    yaVar.setSpanCount(i);
                    return;
                }
                return;
        }
    }
}
