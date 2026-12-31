package defpackage;

import java.io.File;
public final class r40 implements Runnable {
    public final byte a;
    public final e50 b;
    public final b50 c;
    public final File d;

    public r40(e50 e50Var, b50 b50Var, File file, byte b) {
        this.a = b;
        this.b = e50Var;
        this.c = b50Var;
        this.d = file;
    }

    @Override
    public final void run() {
        byte b = this.a;
        File file = this.d;
        b50 b50Var = this.c;
        e50 e50Var = this.b;
        switch (b) {
            case 0:
                e50Var.g.q(b50Var.a, file);
                return;
            default:
                e50Var.g.q(b50Var.a, file);
                return;
        }
    }
}
