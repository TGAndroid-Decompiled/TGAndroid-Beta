package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
public final class nq3 implements Runnable {
    public final byte a;
    public final sq3 b;
    public final File c;

    public nq3(sq3 sq3Var, File file, byte b) {
        this.a = b;
        this.b = sq3Var;
        this.c = file;
    }

    @Override
    public final void run() {
        byte b = this.a;
        File file = this.c;
        sq3 sq3Var = this.b;
        switch (b) {
            case 0:
                if (sq3Var.c && sq3Var.r != null) {
                    MediaController.g0(file.getAbsolutePath(), sq3Var.getContext(), 1, null, null, new oq3(sq3Var, (byte) 1));
                    return;
                }
                return;
            case 1:
                sq3Var.r.c(file);
                if (sq3Var.c && sq3Var.r != null) {
                    hl.d3(new nq3(sq3Var, file, (byte) 2));
                    return;
                }
                return;
            default:
                MediaController.g0(file.getAbsolutePath(), sq3Var.getContext(), 0, null, null, new oq3(sq3Var, (byte) 2));
                return;
        }
    }
}
