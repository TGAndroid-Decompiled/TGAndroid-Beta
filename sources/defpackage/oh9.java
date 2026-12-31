package defpackage;
public final class oh9 implements Runnable {
    public final byte a;
    public final sh9 b;

    public oh9(sh9 sh9Var, byte b) {
        this.a = b;
        this.b = sh9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sh9 sh9Var = this.b;
        switch (b) {
            case 0:
                kh9 kh9Var = sh9Var.d;
                if (!kh9Var.m.isEmpty()) {
                    kh9Var.m.clear();
                    kh9Var.s();
                    return;
                }
                return;
            case 1:
                kh9 kh9Var2 = sh9Var.d;
                if (!kh9Var2.n.isEmpty()) {
                    kh9Var2.n.clear();
                    kh9Var2.s();
                    return;
                }
                return;
            case 2:
                kh9 kh9Var3 = sh9Var.d;
                if (!kh9Var3.o.isEmpty()) {
                    kh9Var3.o.clear();
                    kh9Var3.s();
                    return;
                }
                return;
            case 3:
                sh9Var.d.x(jh9.b);
                return;
            case 4:
                sh9Var.d.x(jh9.d);
                return;
            case 5:
                sh9Var.d.x(jh9.e);
                return;
            default:
                q75 q75Var = sh9Var.e;
                if (q75Var != null && !q75Var.g && !q75Var.i) {
                    q75Var.f();
                }
                ph9 ph9Var = sh9Var.h;
                if (ph9Var != null) {
                    ph9Var.run();
                    return;
                }
                return;
        }
    }
}
