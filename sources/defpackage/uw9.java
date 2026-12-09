package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.r;
public final class uw9 implements Runnable {
    public final byte a = 1;
    public final fx9 b;
    public final bx9 c;
    public final long d;
    public final File e;
    public final boolean f;

    public uw9(fx9 fx9Var, bx9 bx9Var, long j, File file, boolean z) {
        this.b = fx9Var;
        this.c = bx9Var;
        this.d = j;
        this.e = file;
        this.f = z;
    }

    private final void a() {
        fx9 fx9Var = this.b;
        bx9 bx9Var = this.c;
        File file = this.e;
        long j = this.d;
        boolean z = this.f;
        synchronized (fx9Var.g) {
            if (!fx9Var.I && !bx9Var.d && !bx9Var.e) {
                bx9Var.e = true;
                ((vsb) fx9Var.e).b(bx9Var.a, file.length(), file);
                fx9Var.i.post(new uw9(fx9Var, bx9Var, j, file, z));
            }
        }
    }

    @Override
    public final void run() {
        usb usbVar;
        usb usbVar2;
        switch (this.a) {
            case 0:
                a();
                return;
            default:
                fx9 fx9Var = this.b;
                bx9 bx9Var = this.c;
                long j = this.d;
                File file = this.e;
                boolean z = this.f;
                int i = fx9Var.b0;
                if (i != 10 && i != 9) {
                    fx9Var.x(8);
                    fx9Var.m.b("output completed: generation=" + bx9Var.a + ", durationMs=" + j + ", size=" + file.length() + ", hasAudio=" + z);
                    fx9Var.m("completed");
                    wr3 wr3Var = fx9Var.d;
                    long j2 = bx9Var.a;
                    r rVar = (r) wr3Var.b;
                    jw5 jw5Var = rVar.W;
                    if (jw5Var != null) {
                        rVar.W = null;
                        rVar.m0 = true;
                        vsb vsbVar = rVar.U;
                        if (vsbVar == null) {
                            usbVar2 = null;
                        } else {
                            synchronized (vsbVar) {
                                tsb tsbVar = (tsb) vsbVar.c.get(Long.valueOf(j2));
                                if (tsbVar != null && !tsbVar.e) {
                                    usbVar = new usb(Math.max(tsbVar.c, file.length()), tsbVar.f, tsbVar.g, tsbVar.h, tsbVar.i);
                                } else {
                                    usbVar = new usb(file.length(), null, null, null, null);
                                }
                            }
                            usbVar2 = usbVar;
                        }
                        gnc i2 = rVar.i(file, j, usbVar2);
                        i2.t = !z;
                        hu6 hu6Var = new hu6(0, file.getAbsolutePath(), 0, true, 0, 0);
                        hu6Var.x = jw5Var.c;
                        hu6Var.y = jw5Var.d;
                        rVar.f.I(hu6Var, i2, jw5Var.a, jw5Var.b, false, jw5Var.e);
                        vsb vsbVar2 = rVar.U;
                        if (vsbVar2 != null) {
                            vsbVar2.d(false);
                        }
                        rVar.U = null;
                        MediaController.z().b0(false);
                        if (rVar.b0) {
                            rVar.b0 = false;
                            rVar.Q = null;
                        }
                    }
                    if (fx9Var.H) {
                        fx9Var.s();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public uw9(fx9 fx9Var, bx9 bx9Var, File file, long j, boolean z) {
        this.b = fx9Var;
        this.c = bx9Var;
        this.e = file;
        this.d = j;
        this.f = z;
    }
}
