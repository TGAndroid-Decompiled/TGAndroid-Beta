package defpackage;
public final class bc4 implements Runnable {
    public final byte a;
    public final jc4 b;
    public final int c;

    public bc4(jc4 jc4Var, int i, byte b) {
        this.a = b;
        this.b = jc4Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        jc4 jc4Var = this.b;
        switch (b) {
            case 0:
                xc4 xc4Var = jc4Var.g0;
                if (xc4Var != null) {
                    xc4Var.b(jc4Var, i);
                }
                jc4Var.g();
                return;
            case 1:
                jc4Var.F0.add(Integer.valueOf(i));
                return;
            case 2:
                jc4Var.F0.remove(Integer.valueOf(i));
                return;
            default:
                jc4Var.F0.remove(Integer.valueOf(i));
                return;
        }
    }
}
