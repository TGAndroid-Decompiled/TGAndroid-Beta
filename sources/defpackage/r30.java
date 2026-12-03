package defpackage;

import java.io.File;
import java.util.Set;
import org.telegram.messenger.MediaController;
public final class r30 implements Runnable {
    public final byte a;
    public final bj2 b;
    public final long c;
    public final sr6 d;
    public final File e;

    public r30(bj2 bj2Var, long j, sr6 sr6Var, File file, byte b) {
        this.a = b;
        this.b = bj2Var;
        this.c = j;
        this.d = sr6Var;
        this.e = file;
    }

    @Override
    public final void run() {
        byte b = this.a;
        File file = this.e;
        sr6 sr6Var = this.d;
        long j = this.c;
        bj2 bj2Var = this.b;
        switch (b) {
            case 0:
                if (((s30) bj2Var.c).e.remove(Long.valueOf(j))) {
                    r70.b(file);
                    MediaController mediaController = sr6Var.a;
                    if (file.equals(mediaController.k1)) {
                        mediaController.k1 = null;
                        return;
                    }
                    return;
                }
                return;
            default:
                s30 s30Var = (s30) bj2Var.c;
                if (!s30Var.h) {
                    s30Var.e.add(Long.valueOf(j));
                    Set set = r70.a;
                    String absolutePath = file.getAbsolutePath();
                    if (absolutePath != null) {
                        r70.a.add(absolutePath);
                    }
                    sr6Var.a.k1 = file;
                    return;
                }
                return;
        }
    }
}
