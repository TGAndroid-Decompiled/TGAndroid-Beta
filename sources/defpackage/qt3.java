package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
public final class qt3 implements Runnable {
    public final byte a;
    public final vt3 b;
    public final File c;

    public qt3(vt3 vt3Var, File file, byte b) {
        this.a = b;
        this.b = vt3Var;
        this.c = file;
    }

    @Override
    public final void run() {
        byte b = this.a;
        File file = this.c;
        vt3 vt3Var = this.b;
        switch (b) {
            case 0:
                if (vt3Var.c && vt3Var.r != null) {
                    MediaController.b0(file.getAbsolutePath(), vt3Var.getContext(), 1, null, null, new rt3(vt3Var, (byte) 1));
                    return;
                }
                return;
            case 1:
                vt3Var.r.c(file);
                if (vt3Var.c && vt3Var.r != null) {
                    nm.h3(new qt3(vt3Var, file, (byte) 2));
                    return;
                }
                return;
            default:
                MediaController.b0(file.getAbsolutePath(), vt3Var.getContext(), 0, null, null, new rt3(vt3Var, (byte) 2));
                return;
        }
    }
}
