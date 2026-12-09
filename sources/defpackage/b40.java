package defpackage;

import java.io.File;
import java.util.Set;
import org.telegram.messenger.MediaController;
public final class b40 implements Runnable {
    public final byte a;
    public final jj2 b;
    public final long c;
    public final nt6 d;
    public final File e;

    public b40(jj2 jj2Var, long j, nt6 nt6Var, File file, byte b) {
        this.a = b;
        this.b = jj2Var;
        this.c = j;
        this.d = nt6Var;
        this.e = file;
    }

    @Override
    public final void run() {
        byte b = this.a;
        File file = this.e;
        nt6 nt6Var = this.d;
        long j = this.c;
        jj2 jj2Var = this.b;
        switch (b) {
            case 0:
                if (((c40) jj2Var.c).e.remove(Long.valueOf(j))) {
                    b80.b(file);
                    MediaController mediaController = nt6Var.a;
                    if (file.equals(mediaController.k1)) {
                        mediaController.k1 = null;
                        return;
                    }
                    return;
                }
                return;
            default:
                c40 c40Var = (c40) jj2Var.c;
                if (!c40Var.h) {
                    c40Var.e.add(Long.valueOf(j));
                    Set set = b80.a;
                    String absolutePath = file.getAbsolutePath();
                    if (absolutePath != null) {
                        b80.a.add(absolutePath);
                    }
                    nt6Var.a.k1 = file;
                    return;
                }
                return;
        }
    }
}
