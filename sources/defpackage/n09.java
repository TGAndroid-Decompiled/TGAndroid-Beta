package defpackage;
public final class n09 implements Runnable {
    public final byte a;
    public final b19 b;
    public final int c;

    public n09(b19 b19Var, int i, byte b) {
        this.a = b;
        this.b = b19Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        b19 b19Var = this.b;
        switch (b) {
            case 0:
                b19Var.f.scrollBy(0, i);
                return;
            default:
                ya yaVar = b19Var.f;
                if (yaVar != null) {
                    yaVar.setSpanCount(i);
                    return;
                }
                return;
        }
    }
}
