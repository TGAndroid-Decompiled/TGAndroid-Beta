package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
public final class at3 implements Runnable {
    public final byte a;
    public final ft3 b;
    public final File c;

    public at3(ft3 ft3Var, File file, byte b) {
        this.a = b;
        this.b = ft3Var;
        this.c = file;
    }

    @Override
    public final void run() {
        byte b = this.a;
        File file = this.c;
        ft3 ft3Var = this.b;
        switch (b) {
            case 0:
                if (ft3Var.c && ft3Var.r != null) {
                    MediaController.b0(file.getAbsolutePath(), ft3Var.getContext(), 1, null, null, new bt3(ft3Var, (byte) 1));
                    return;
                }
                return;
            case 1:
                ft3Var.r.c(file);
                if (ft3Var.c && ft3Var.r != null) {
                    bm.f3(new at3(ft3Var, file, (byte) 2));
                    return;
                }
                return;
            default:
                MediaController.b0(file.getAbsolutePath(), ft3Var.getContext(), 0, null, null, new bt3(ft3Var, (byte) 2));
                return;
        }
    }
}
