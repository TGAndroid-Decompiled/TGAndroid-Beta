package defpackage;

import java.io.File;
public final class m40 implements Runnable {
    public final byte a;
    public final a50 b;
    public final x40 c;
    public final File d;

    public m40(a50 a50Var, x40 x40Var, File file, byte b) {
        this.a = b;
        this.b = a50Var;
        this.c = x40Var;
        this.d = file;
    }

    @Override
    public final void run() {
        byte b = this.a;
        File file = this.d;
        x40 x40Var = this.c;
        a50 a50Var = this.b;
        switch (b) {
            case 0:
                a50Var.g.V(x40Var.a, file);
                return;
            default:
                a50Var.g.V(x40Var.a, file);
                return;
        }
    }
}
