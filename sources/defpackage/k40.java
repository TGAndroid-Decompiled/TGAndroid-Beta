package defpackage;

import java.io.File;
import java.util.Set;
import org.telegram.messenger.MediaController;
public final class k40 implements Runnable {
    public final byte a;
    public final yk2 b;
    public final long c;
    public final a07 d;
    public final File e;

    public k40(yk2 yk2Var, long j, a07 a07Var, File file, byte b) {
        this.a = b;
        this.b = yk2Var;
        this.c = j;
        this.d = a07Var;
        this.e = file;
    }

    @Override
    public final void run() {
        byte b = this.a;
        File file = this.e;
        a07 a07Var = this.d;
        long j = this.c;
        yk2 yk2Var = this.b;
        switch (b) {
            case 0:
                if (((l40) yk2Var.c).e.remove(Long.valueOf(j))) {
                    Set set = n80.a;
                    String absolutePath = file.getAbsolutePath();
                    if (absolutePath != null) {
                        n80.a.remove(absolutePath);
                    }
                    MediaController mediaController = a07Var.a;
                    if (file.equals(mediaController.k1)) {
                        mediaController.k1 = null;
                        return;
                    }
                    return;
                }
                return;
            default:
                l40 l40Var = (l40) yk2Var.c;
                if (!l40Var.i) {
                    l40Var.e.add(Long.valueOf(j));
                    Set set2 = n80.a;
                    String absolutePath2 = file.getAbsolutePath();
                    if (absolutePath2 != null) {
                        n80.a.add(absolutePath2);
                    }
                    a07Var.a.k1 = file;
                    return;
                }
                return;
        }
    }
}
