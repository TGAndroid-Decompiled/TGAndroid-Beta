package defpackage;

import java.io.File;
public final class c40 implements Runnable {
    public final byte a;
    public final q40 b;
    public final n40 c;
    public final File d;

    public c40(q40 q40Var, n40 n40Var, File file, byte b) {
        this.a = b;
        this.b = q40Var;
        this.c = n40Var;
        this.d = file;
    }

    @Override
    public final void run() {
        byte b = this.a;
        File file = this.d;
        n40 n40Var = this.c;
        q40 q40Var = this.b;
        switch (b) {
            case 0:
                q40Var.g.S(n40Var.a, file);
                return;
            default:
                q40Var.g.S(n40Var.a, file);
                return;
        }
    }
}
