package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
public final class ir3 implements Runnable {
    public final byte a;
    public final nr3 b;
    public final File c;

    public ir3(nr3 nr3Var, File file, byte b) {
        this.a = b;
        this.b = nr3Var;
        this.c = file;
    }

    @Override
    public final void run() {
        byte b = this.a;
        File file = this.c;
        nr3 nr3Var = this.b;
        switch (b) {
            case 0:
                if (nr3Var.c && nr3Var.r != null) {
                    MediaController.g0(file.getAbsolutePath(), nr3Var.getContext(), 1, null, null, new jr3(nr3Var, (byte) 1));
                    return;
                }
                return;
            case 1:
                nr3Var.r.c(file);
                if (nr3Var.c && nr3Var.r != null) {
                    gl.d3(new ir3(nr3Var, file, (byte) 2));
                    return;
                }
                return;
            default:
                MediaController.g0(file.getAbsolutePath(), nr3Var.getContext(), 0, null, null, new jr3(nr3Var, (byte) 2));
                return;
        }
    }
}
