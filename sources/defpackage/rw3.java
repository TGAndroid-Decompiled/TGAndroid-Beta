package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
public final class rw3 implements Runnable {
    public final byte a;
    public final ww3 b;
    public final File c;

    public rw3(ww3 ww3Var, File file, byte b) {
        this.a = b;
        this.b = ww3Var;
        this.c = file;
    }

    @Override
    public final void run() {
        byte b = this.a;
        File file = this.c;
        ww3 ww3Var = this.b;
        switch (b) {
            case 0:
                if (ww3Var.c && ww3Var.r != null) {
                    MediaController.b0(file.getAbsolutePath(), ww3Var.getContext(), 1, null, null, new sw3(ww3Var, (byte) 1));
                    return;
                }
                return;
            case 1:
                ww3Var.r.c(file);
                if (ww3Var.c && ww3Var.r != null) {
                    an.h3(new rw3(ww3Var, file, (byte) 2));
                    return;
                }
                return;
            default:
                MediaController.b0(file.getAbsolutePath(), ww3Var.getContext(), 0, null, null, new sw3(ww3Var, (byte) 2));
                return;
        }
    }
}
