package defpackage;

import java.io.File;
public final class l50 implements Runnable {
    public final byte a;
    public final y50 b;
    public final v50 c;
    public final File d;

    public l50(y50 y50Var, v50 v50Var, File file, byte b) {
        this.a = b;
        this.b = y50Var;
        this.c = v50Var;
        this.d = file;
    }

    @Override
    public final void run() {
        byte b = this.a;
        File file = this.d;
        v50 v50Var = this.c;
        y50 y50Var = this.b;
        switch (b) {
            case 0:
                y50Var.g.z(v50Var.a, file);
                return;
            default:
                y50Var.g.z(v50Var.a, file);
                return;
        }
    }
}
