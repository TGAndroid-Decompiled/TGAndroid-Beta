package defpackage;

import java.io.File;
import java.util.Set;
import org.telegram.messenger.MediaController;
public final class j50 implements Runnable {
    public final byte a;
    public final sa7 b;
    public final long c;
    public final e17 d;
    public final File e;

    public j50(sa7 sa7Var, long j, e17 e17Var, File file, byte b) {
        this.a = b;
        this.b = sa7Var;
        this.c = j;
        this.d = e17Var;
        this.e = file;
    }

    @Override
    public final void run() {
        byte b = this.a;
        File file = this.e;
        e17 e17Var = this.d;
        long j = this.c;
        sa7 sa7Var = this.b;
        switch (b) {
            case 0:
                if (((k50) sa7Var.c).e.remove(Long.valueOf(j))) {
                    Set set = l90.a;
                    String absolutePath = file.getAbsolutePath();
                    if (absolutePath != null) {
                        l90.a.remove(absolutePath);
                    }
                    MediaController mediaController = e17Var.a;
                    if (file.equals(mediaController.k1)) {
                        mediaController.k1 = null;
                        return;
                    }
                    return;
                }
                return;
            default:
                k50 k50Var = (k50) sa7Var.c;
                if (!k50Var.i) {
                    k50Var.e.add(Long.valueOf(j));
                    Set set2 = l90.a;
                    String absolutePath2 = file.getAbsolutePath();
                    if (absolutePath2 != null) {
                        l90.a.add(absolutePath2);
                    }
                    e17Var.a.k1 = file;
                    return;
                }
                return;
        }
    }
}
