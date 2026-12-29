package defpackage;
public final class l75 implements Runnable {
    public final byte a;
    public final i24 b;
    public final int c;

    public l75(i24 i24Var, int i, byte b) {
        this.a = b;
        this.b = i24Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        i24 i24Var = this.b;
        switch (b) {
            case 0:
                v37 v37Var = ((n75) ((cl2) i24Var.f).d).d;
                if (v37Var != null) {
                    v37Var.j(i);
                    return;
                }
                return;
            default:
                v37 v37Var2 = ((n75) ((cl2) i24Var.f).d).d;
                if (v37Var2 != null) {
                    v37Var2.k(i);
                    return;
                }
                return;
        }
    }
}
