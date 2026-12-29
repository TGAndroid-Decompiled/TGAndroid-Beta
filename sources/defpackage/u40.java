package defpackage;

import java.io.File;
import java.util.Set;
import org.telegram.messenger.MediaController;
public final class u40 implements Runnable {
    public final byte a;
    public final c57 b;
    public final long c;
    public final mv6 d;
    public final File e;

    public u40(c57 c57Var, long j, mv6 mv6Var, File file, byte b) {
        this.a = b;
        this.b = c57Var;
        this.c = j;
        this.d = mv6Var;
        this.e = file;
    }

    @Override
    public final void run() {
        byte b = this.a;
        File file = this.e;
        mv6 mv6Var = this.d;
        long j = this.c;
        c57 c57Var = this.b;
        switch (b) {
            case 0:
                if (((v40) c57Var.c).e.remove(Long.valueOf(j))) {
                    Set set = v80.a;
                    String absolutePath = file.getAbsolutePath();
                    if (absolutePath != null) {
                        v80.a.remove(absolutePath);
                    }
                    MediaController mediaController = mv6Var.a;
                    if (file.equals(mediaController.k1)) {
                        mediaController.k1 = null;
                        return;
                    }
                    return;
                }
                return;
            default:
                v40 v40Var = (v40) c57Var.c;
                if (!v40Var.i) {
                    v40Var.e.add(Long.valueOf(j));
                    Set set2 = v80.a;
                    String absolutePath2 = file.getAbsolutePath();
                    if (absolutePath2 != null) {
                        v80.a.add(absolutePath2);
                    }
                    mv6Var.a.k1 = file;
                    return;
                }
                return;
        }
    }
}
