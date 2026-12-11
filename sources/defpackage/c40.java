package defpackage;

import java.io.File;
public final class c40 implements Runnable {
    public final byte a;
    public final p40 b;
    public final n40 c;
    public final File d;

    public c40(p40 p40Var, n40 n40Var, File file, byte b) {
        this.a = b;
        this.b = p40Var;
        this.c = n40Var;
        this.d = file;
    }

    @Override
    public final void run() {
        byte b = this.a;
        File file = this.d;
        n40 n40Var = this.c;
        p40 p40Var = this.b;
        switch (b) {
            case 0:
                p40Var.g.H(n40Var.a, file);
                return;
            default:
                p40Var.g.H(n40Var.a, file);
                return;
        }
    }
}
