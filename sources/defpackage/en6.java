package defpackage;
public final class en6 implements Runnable {
    public final byte a;
    public final mn6 b;
    public final int c;

    public en6(mn6 mn6Var, int i, byte b) {
        this.a = b;
        this.b = mn6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        mn6 mn6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new en6(mn6Var, i, (byte) 1));
                return;
            case 1:
                mn6Var.z(i);
                return;
            default:
                mn6Var.f.f[i].E(1.0f);
                return;
        }
    }
}
