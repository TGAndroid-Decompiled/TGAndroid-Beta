package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
public final class js3 implements Runnable {
    public final byte a;
    public final os3 b;
    public final File c;

    public js3(os3 os3Var, File file, byte b) {
        this.a = b;
        this.b = os3Var;
        this.c = file;
    }

    @Override
    public final void run() {
        byte b = this.a;
        File file = this.c;
        os3 os3Var = this.b;
        switch (b) {
            case 0:
                if (os3Var.c && os3Var.r != null) {
                    MediaController.c0(file.getAbsolutePath(), os3Var.getContext(), 1, null, null, new ks3(os3Var, (byte) 1));
                    return;
                }
                return;
            case 1:
                os3Var.r.c(file);
                if (os3Var.c && os3Var.r != null) {
                    am.f3(new js3(os3Var, file, (byte) 2));
                    return;
                }
                return;
            default:
                MediaController.c0(file.getAbsolutePath(), os3Var.getContext(), 0, null, null, new ks3(os3Var, (byte) 2));
                return;
        }
    }
}
