package defpackage;
public final class ts7 implements Runnable {
    public final byte a;
    public final jt7 b;
    public final kt7 c;

    public ts7(jt7 jt7Var, kt7 kt7Var, byte b) {
        this.a = b;
        this.b = jt7Var;
        this.c = kt7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kt7 kt7Var = this.c;
        jt7 jt7Var = this.b;
        switch (b) {
            case 0:
                jt7Var.z0(kt7Var.g);
                return;
            case 1:
                jt7Var.z0(kt7Var.h);
                return;
            case 2:
                jt7Var.z0(kt7Var.d);
                return;
            default:
                jt7Var.getClass();
                if (!kt7Var.j) {
                    kt7Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        et7 et7Var = jt7Var.b[i].g;
                        if (et7Var != null) {
                            et7Var.h3.O(true);
                        }
                    }
                    return;
                }
                return;
        }
    }
}
