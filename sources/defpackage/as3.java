package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
public final class as3 implements Runnable {
    public final byte a;
    public final fs3 b;
    public final File c;

    public as3(fs3 fs3Var, File file, byte b) {
        this.a = b;
        this.b = fs3Var;
        this.c = file;
    }

    @Override
    public final void run() {
        byte b = this.a;
        File file = this.c;
        fs3 fs3Var = this.b;
        switch (b) {
            case 0:
                if (fs3Var.c && fs3Var.r != null) {
                    MediaController.b0(file.getAbsolutePath(), fs3Var.getContext(), 1, null, null, new bs3(fs3Var, (byte) 1));
                    return;
                }
                return;
            case 1:
                fs3Var.r.c(file);
                if (fs3Var.c && fs3Var.r != null) {
                    pm.h3(new as3(fs3Var, file, (byte) 2));
                    return;
                }
                return;
            default:
                MediaController.b0(file.getAbsolutePath(), fs3Var.getContext(), 0, null, null, new bs3(fs3Var, (byte) 2));
                return;
        }
    }
}
