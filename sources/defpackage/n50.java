package defpackage;

import java.io.File;
public final class n50 implements Runnable {
    public final byte a;
    public final a60 b;
    public final x50 c;
    public final File d;

    public n50(a60 a60Var, x50 x50Var, File file, byte b) {
        this.a = b;
        this.b = a60Var;
        this.c = x50Var;
        this.d = file;
    }

    @Override
    public final void run() {
        byte b = this.a;
        File file = this.d;
        x50 x50Var = this.c;
        a60 a60Var = this.b;
        switch (b) {
            case 0:
                a60Var.g.D(x50Var.a, file);
                return;
            default:
                a60Var.g.D(x50Var.a, file);
                return;
        }
    }
}
