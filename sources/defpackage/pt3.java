package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
public final class pt3 implements Runnable {
    public final byte a;
    public final ut3 b;
    public final File c;

    public pt3(ut3 ut3Var, File file, byte b) {
        this.a = b;
        this.b = ut3Var;
        this.c = file;
    }

    @Override
    public final void run() {
        byte b = this.a;
        File file = this.c;
        ut3 ut3Var = this.b;
        switch (b) {
            case 0:
                if (ut3Var.c && ut3Var.r != null) {
                    MediaController.b0(file.getAbsolutePath(), ut3Var.getContext(), 1, null, null, new qt3(ut3Var, (byte) 1));
                    return;
                }
                return;
            case 1:
                ut3Var.r.c(file);
                if (ut3Var.c && ut3Var.r != null) {
                    nm.h3(new pt3(ut3Var, file, (byte) 2));
                    return;
                }
                return;
            default:
                MediaController.b0(file.getAbsolutePath(), ut3Var.getContext(), 0, null, null, new qt3(ut3Var, (byte) 2));
                return;
        }
    }
}
