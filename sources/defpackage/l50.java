package defpackage;

import java.io.File;
import java.util.Set;
import org.telegram.messenger.MediaController;
public final class l50 implements Runnable {
    public final byte a;
    public final ab7 b;
    public final long c;
    public final l17 d;
    public final File e;

    public l50(ab7 ab7Var, long j, l17 l17Var, File file, byte b) {
        this.a = b;
        this.b = ab7Var;
        this.c = j;
        this.d = l17Var;
        this.e = file;
    }

    @Override
    public final void run() {
        byte b = this.a;
        File file = this.e;
        l17 l17Var = this.d;
        long j = this.c;
        ab7 ab7Var = this.b;
        switch (b) {
            case 0:
                if (((m50) ab7Var.c).e.remove(Long.valueOf(j))) {
                    Set set = n90.a;
                    String absolutePath = file.getAbsolutePath();
                    if (absolutePath != null) {
                        n90.a.remove(absolutePath);
                    }
                    MediaController mediaController = l17Var.a;
                    if (file.equals(mediaController.k1)) {
                        mediaController.k1 = null;
                        return;
                    }
                    return;
                }
                return;
            default:
                m50 m50Var = (m50) ab7Var.c;
                if (!m50Var.i) {
                    m50Var.e.add(Long.valueOf(j));
                    Set set2 = n90.a;
                    String absolutePath2 = file.getAbsolutePath();
                    if (absolutePath2 != null) {
                        n90.a.add(absolutePath2);
                    }
                    l17Var.a.k1 = file;
                    return;
                }
                return;
        }
    }
}
