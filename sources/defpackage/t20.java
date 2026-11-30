package defpackage;

import java.io.File;
import java.util.Set;
import org.telegram.messenger.MediaController;
public final class t20 implements Runnable {
    public final byte a;
    public final uh2 b;
    public final long c;
    public final aq6 d;
    public final File e;

    public t20(uh2 uh2Var, long j, aq6 aq6Var, File file, byte b) {
        this.a = b;
        this.b = uh2Var;
        this.c = j;
        this.d = aq6Var;
        this.e = file;
    }

    @Override
    public final void run() {
        byte b = this.a;
        File file = this.e;
        aq6 aq6Var = this.d;
        long j = this.c;
        uh2 uh2Var = this.b;
        switch (b) {
            case 0:
                if (((u20) uh2Var.c).e.remove(Long.valueOf(j))) {
                    t60.b(file);
                    MediaController mediaController = aq6Var.a;
                    if (file.equals(mediaController.k1)) {
                        mediaController.k1 = null;
                        return;
                    }
                    return;
                }
                return;
            default:
                u20 u20Var = (u20) uh2Var.c;
                if (!u20Var.h) {
                    u20Var.e.add(Long.valueOf(j));
                    Set set = t60.a;
                    String absolutePath = file.getAbsolutePath();
                    if (absolutePath != null) {
                        t60.a.add(absolutePath);
                    }
                    aq6Var.a.k1 = file;
                    return;
                }
                return;
        }
    }
}
