package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
public final class qv3 implements Runnable {
    public final byte a;
    public final vv3 b;
    public final File c;

    public qv3(vv3 vv3Var, File file, byte b) {
        this.a = b;
        this.b = vv3Var;
        this.c = file;
    }

    @Override
    public final void run() {
        byte b = this.a;
        File file = this.c;
        vv3 vv3Var = this.b;
        switch (b) {
            case 0:
                if (vv3Var.c && vv3Var.r != null) {
                    MediaController.b0(file.getAbsolutePath(), vv3Var.getContext(), 1, null, null, new rv3(vv3Var, (byte) 1));
                    return;
                }
                return;
            case 1:
                vv3Var.r.c(file);
                if (vv3Var.c && vv3Var.r != null) {
                    cm.f3(new qv3(vv3Var, file, (byte) 2));
                    return;
                }
                return;
            default:
                MediaController.b0(file.getAbsolutePath(), vv3Var.getContext(), 0, null, null, new rv3(vv3Var, (byte) 2));
                return;
        }
    }
}
