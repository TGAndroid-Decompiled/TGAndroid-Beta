package defpackage;

import java.io.File;
import java.util.Set;
import org.telegram.messenger.MediaController;
public final class a40 implements Runnable {
    public final byte a;
    public final vj2 b;
    public final long c;
    public final du6 d;
    public final File e;

    public a40(vj2 vj2Var, long j, du6 du6Var, File file, byte b) {
        this.a = b;
        this.b = vj2Var;
        this.c = j;
        this.d = du6Var;
        this.e = file;
    }

    @Override
    public final void run() {
        byte b = this.a;
        File file = this.e;
        du6 du6Var = this.d;
        long j = this.c;
        vj2 vj2Var = this.b;
        switch (b) {
            case 0:
                if (((b40) vj2Var.c).e.remove(Long.valueOf(j))) {
                    Set set = c80.a;
                    String absolutePath = file.getAbsolutePath();
                    if (absolutePath != null) {
                        c80.a.remove(absolutePath);
                    }
                    MediaController mediaController = du6Var.a;
                    if (file.equals(mediaController.h1)) {
                        mediaController.h1 = null;
                        return;
                    }
                    return;
                }
                return;
            default:
                b40 b40Var = (b40) vj2Var.c;
                if (!b40Var.i) {
                    b40Var.e.add(Long.valueOf(j));
                    Set set2 = c80.a;
                    String absolutePath2 = file.getAbsolutePath();
                    if (absolutePath2 != null) {
                        c80.a.add(absolutePath2);
                    }
                    du6Var.a.h1 = file;
                    return;
                }
                return;
        }
    }
}
