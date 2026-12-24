package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
public final class dt3 implements Runnable {
    public final byte a;
    public final it3 b;
    public final File c;

    public dt3(it3 it3Var, File file, byte b) {
        this.a = b;
        this.b = it3Var;
        this.c = file;
    }

    @Override
    public final void run() {
        byte b = this.a;
        File file = this.c;
        it3 it3Var = this.b;
        switch (b) {
            case 0:
                if (it3Var.c && it3Var.r != null) {
                    MediaController.b0(file.getAbsolutePath(), it3Var.getContext(), 1, null, null, new et3(it3Var, (byte) 1));
                    return;
                }
                return;
            case 1:
                it3Var.r.c(file);
                if (it3Var.c && it3Var.r != null) {
                    bm.g3(new dt3(it3Var, file, (byte) 2));
                    return;
                }
                return;
            default:
                MediaController.b0(file.getAbsolutePath(), it3Var.getContext(), 0, null, null, new et3(it3Var, (byte) 2));
                return;
        }
    }
}
