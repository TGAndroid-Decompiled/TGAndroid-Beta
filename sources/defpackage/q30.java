package defpackage;

import java.io.File;
import java.util.Set;
import org.telegram.messenger.MediaController;
public final class q30 implements Runnable {
    public final byte a;
    public final aj2 b;
    public final long c;
    public final qr6 d;
    public final File e;

    public q30(aj2 aj2Var, long j, qr6 qr6Var, File file, byte b) {
        this.a = b;
        this.b = aj2Var;
        this.c = j;
        this.d = qr6Var;
        this.e = file;
    }

    @Override
    public final void run() {
        byte b = this.a;
        File file = this.e;
        qr6 qr6Var = this.d;
        long j = this.c;
        aj2 aj2Var = this.b;
        switch (b) {
            case 0:
                if (((r30) aj2Var.c).e.remove(Long.valueOf(j))) {
                    q70.b(file);
                    MediaController mediaController = qr6Var.a;
                    if (file.equals(mediaController.k1)) {
                        mediaController.k1 = null;
                        return;
                    }
                    return;
                }
                return;
            default:
                r30 r30Var = (r30) aj2Var.c;
                if (!r30Var.h) {
                    r30Var.e.add(Long.valueOf(j));
                    Set set = q70.a;
                    String absolutePath = file.getAbsolutePath();
                    if (absolutePath != null) {
                        q70.a.add(absolutePath);
                    }
                    qr6Var.a.k1 = file;
                    return;
                }
                return;
        }
    }
}
