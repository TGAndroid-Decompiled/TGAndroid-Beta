package defpackage;

import java.io.File;
import java.util.Set;
import org.telegram.messenger.MediaController;
public final class a40 implements Runnable {
    public final byte a;
    public final jj2 b;
    public final long c;
    public final ft6 d;
    public final File e;

    public a40(jj2 jj2Var, long j, ft6 ft6Var, File file, byte b) {
        this.a = b;
        this.b = jj2Var;
        this.c = j;
        this.d = ft6Var;
        this.e = file;
    }

    @Override
    public final void run() {
        byte b = this.a;
        File file = this.e;
        ft6 ft6Var = this.d;
        long j = this.c;
        jj2 jj2Var = this.b;
        switch (b) {
            case 0:
                if (((b40) jj2Var.c).e.remove(Long.valueOf(j))) {
                    Set set = b80.a;
                    String absolutePath = file.getAbsolutePath();
                    if (absolutePath != null) {
                        b80.a.remove(absolutePath);
                    }
                    MediaController mediaController = ft6Var.a;
                    if (file.equals(mediaController.h1)) {
                        mediaController.h1 = null;
                        return;
                    }
                    return;
                }
                return;
            default:
                b40 b40Var = (b40) jj2Var.c;
                if (!b40Var.h) {
                    b40Var.e.add(Long.valueOf(j));
                    Set set2 = b80.a;
                    String absolutePath2 = file.getAbsolutePath();
                    if (absolutePath2 != null) {
                        b80.a.add(absolutePath2);
                    }
                    ft6Var.a.h1 = file;
                    return;
                }
                return;
        }
    }
}
