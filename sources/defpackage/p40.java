package defpackage;

import java.io.File;
import java.util.Set;
import org.telegram.messenger.MediaController;
public final class p40 implements Runnable {
    public final byte a;
    public final e17 b;
    public final long c;
    public final pr6 d;
    public final File e;

    public p40(e17 e17Var, long j, pr6 pr6Var, File file, byte b) {
        this.a = b;
        this.b = e17Var;
        this.c = j;
        this.d = pr6Var;
        this.e = file;
    }

    @Override
    public final void run() {
        byte b = this.a;
        File file = this.e;
        pr6 pr6Var = this.d;
        long j = this.c;
        e17 e17Var = this.b;
        switch (b) {
            case 0:
                if (((q40) e17Var.c).e.remove(Long.valueOf(j))) {
                    Set set = q80.a;
                    String absolutePath = file.getAbsolutePath();
                    if (absolutePath != null) {
                        q80.a.remove(absolutePath);
                    }
                    MediaController mediaController = pr6Var.a;
                    if (file.equals(mediaController.k1)) {
                        mediaController.k1 = null;
                        return;
                    }
                    return;
                }
                return;
            default:
                q40 q40Var = (q40) e17Var.c;
                if (!q40Var.i) {
                    q40Var.e.add(Long.valueOf(j));
                    Set set2 = q80.a;
                    String absolutePath2 = file.getAbsolutePath();
                    if (absolutePath2 != null) {
                        q80.a.add(absolutePath2);
                    }
                    pr6Var.a.k1 = file;
                    return;
                }
                return;
        }
    }
}
