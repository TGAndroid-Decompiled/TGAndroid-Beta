package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
public final class ds3 implements Runnable {
    public final byte a;
    public final is3 b;
    public final File c;

    public ds3(is3 is3Var, File file, byte b) {
        this.a = b;
        this.b = is3Var;
        this.c = file;
    }

    @Override
    public final void run() {
        byte b = this.a;
        File file = this.c;
        is3 is3Var = this.b;
        switch (b) {
            case 0:
                if (is3Var.c && is3Var.r != null) {
                    MediaController.g0(file.getAbsolutePath(), is3Var.getContext(), 1, null, null, new es3(is3Var, (byte) 1));
                    return;
                }
                return;
            case 1:
                is3Var.r.c(file);
                if (is3Var.c && is3Var.r != null) {
                    pl.e3(new ds3(is3Var, file, (byte) 2));
                    return;
                }
                return;
            default:
                MediaController.g0(file.getAbsolutePath(), is3Var.getContext(), 0, null, null, new es3(is3Var, (byte) 2));
                return;
        }
    }
}
