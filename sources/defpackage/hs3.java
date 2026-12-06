package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
public final class hs3 implements Runnable {
    public final byte a;
    public final ms3 b;
    public final File c;

    public hs3(ms3 ms3Var, File file, byte b) {
        this.a = b;
        this.b = ms3Var;
        this.c = file;
    }

    @Override
    public final void run() {
        byte b = this.a;
        File file = this.c;
        ms3 ms3Var = this.b;
        switch (b) {
            case 0:
                if (ms3Var.c && ms3Var.r != null) {
                    MediaController.g0(file.getAbsolutePath(), ms3Var.getContext(), 1, null, null, new is3(ms3Var, (byte) 1));
                    return;
                }
                return;
            case 1:
                ms3Var.r.c(file);
                if (ms3Var.c && ms3Var.r != null) {
                    ul.e3(new hs3(ms3Var, file, (byte) 2));
                    return;
                }
                return;
            default:
                MediaController.g0(file.getAbsolutePath(), ms3Var.getContext(), 0, null, null, new is3(ms3Var, (byte) 2));
                return;
        }
    }
}
