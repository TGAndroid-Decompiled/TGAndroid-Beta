package defpackage;
public final class hs7 implements Runnable {
    public final byte a;
    public final jt7 b;
    public final int c;

    public hs7(jt7 jt7Var, int i, byte b) {
        this.a = b;
        this.b = jt7Var;
        this.c = i;
    }

    @Override
    public final void run() {
        et7 et7Var;
        byte b = this.a;
        int i = this.c;
        jt7 jt7Var = this.b;
        switch (b) {
            case 0:
                jt7Var.X1(i);
                return;
            case 1:
                if (!jt7Var.h && (et7Var = jt7Var.b[i].g) != null) {
                    et7Var.post(new hs7(jt7Var, i, (byte) 2));
                    return;
                }
                return;
            case 2:
                jt7Var.C1(i);
                return;
            case 3:
                jt7Var.E1(i);
                jt7Var.C1(i);
                jt7Var.X1(i);
                return;
            default:
                jt7Var.E1(i);
                jt7Var.C1(i);
                jt7Var.f2();
                jt7Var.c2(i, false);
                return;
        }
    }
}
