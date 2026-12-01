package defpackage;

import java.io.File;
import java.util.Set;
import org.telegram.messenger.MediaController;
public final class d30 implements Runnable {
    public final byte a;
    public final ni2 b;
    public final long c;
    public final xq6 d;
    public final File e;

    public d30(ni2 ni2Var, long j, xq6 xq6Var, File file, byte b) {
        this.a = b;
        this.b = ni2Var;
        this.c = j;
        this.d = xq6Var;
        this.e = file;
    }

    @Override
    public final void run() {
        byte b = this.a;
        File file = this.e;
        xq6 xq6Var = this.d;
        long j = this.c;
        ni2 ni2Var = this.b;
        switch (b) {
            case 0:
                if (((e30) ni2Var.c).e.remove(Long.valueOf(j))) {
                    d70.b(file);
                    MediaController mediaController = xq6Var.a;
                    if (file.equals(mediaController.k1)) {
                        mediaController.k1 = null;
                        return;
                    }
                    return;
                }
                return;
            default:
                e30 e30Var = (e30) ni2Var.c;
                if (!e30Var.h) {
                    e30Var.e.add(Long.valueOf(j));
                    Set set = d70.a;
                    String absolutePath = file.getAbsolutePath();
                    if (absolutePath != null) {
                        d70.a.add(absolutePath);
                    }
                    xq6Var.a.k1 = file;
                    return;
                }
                return;
        }
    }
}
