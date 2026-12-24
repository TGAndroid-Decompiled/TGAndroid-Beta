package defpackage;
public final class ab9 implements Runnable {
    public final byte a;
    public final ob9 b;
    public final int c;

    public ab9(ob9 ob9Var, int i, byte b) {
        this.a = b;
        this.b = ob9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ob9 ob9Var = this.b;
        switch (b) {
            case 0:
                ob9Var.f.scrollBy(0, i);
                return;
            default:
                za zaVar = ob9Var.f;
                if (zaVar != null) {
                    zaVar.setSpanCount(i);
                    return;
                }
                return;
        }
    }
}
