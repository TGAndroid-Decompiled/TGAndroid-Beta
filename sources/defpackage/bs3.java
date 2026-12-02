package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
public final class bs3 implements Runnable {
    public final byte a;
    public final gs3 b;
    public final File c;

    public bs3(gs3 gs3Var, File file, byte b) {
        this.a = b;
        this.b = gs3Var;
        this.c = file;
    }

    @Override
    public final void run() {
        byte b = this.a;
        File file = this.c;
        gs3 gs3Var = this.b;
        switch (b) {
            case 0:
                if (gs3Var.c && gs3Var.r != null) {
                    MediaController.f0(file.getAbsolutePath(), gs3Var.getContext(), 1, null, null, new cs3(gs3Var, (byte) 1));
                    return;
                }
                return;
            case 1:
                gs3Var.r.c(file);
                if (gs3Var.c && gs3Var.r != null) {
                    ol.d3(new bs3(gs3Var, file, (byte) 2));
                    return;
                }
                return;
            default:
                MediaController.f0(file.getAbsolutePath(), gs3Var.getContext(), 0, null, null, new cs3(gs3Var, (byte) 2));
                return;
        }
    }
}
