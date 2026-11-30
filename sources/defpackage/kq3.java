package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
public final class kq3 implements Runnable {
    public final byte a;
    public final pq3 b;
    public final File c;

    public kq3(pq3 pq3Var, File file, byte b) {
        this.a = b;
        this.b = pq3Var;
        this.c = file;
    }

    @Override
    public final void run() {
        byte b = this.a;
        File file = this.c;
        pq3 pq3Var = this.b;
        switch (b) {
            case 0:
                if (pq3Var.c && pq3Var.r != null) {
                    MediaController.h0(file.getAbsolutePath(), pq3Var.getContext(), 1, null, null, new lq3(pq3Var, (byte) 1));
                    return;
                }
                return;
            case 1:
                pq3Var.r.c(file);
                if (pq3Var.c && pq3Var.r != null) {
                    gl.d3(new kq3(pq3Var, file, (byte) 2));
                    return;
                }
                return;
            default:
                MediaController.h0(file.getAbsolutePath(), pq3Var.getContext(), 0, null, null, new lq3(pq3Var, (byte) 2));
                return;
        }
    }
}
