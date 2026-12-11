package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.r;
public final class kw9 implements Runnable {
    public final byte a = 1;
    public final ww9 b;
    public final sw9 c;
    public final long d;
    public final File e;
    public final boolean f;

    public kw9(ww9 ww9Var, sw9 sw9Var, long j, File file, boolean z) {
        this.b = ww9Var;
        this.c = sw9Var;
        this.d = j;
        this.e = file;
        this.f = z;
    }

    private final void a() {
        ww9 ww9Var = this.b;
        sw9 sw9Var = this.c;
        File file = this.e;
        long j = this.d;
        boolean z = this.f;
        synchronized (ww9Var.g) {
            if (!ww9Var.I && !sw9Var.d && !sw9Var.e) {
                sw9Var.e = true;
                ((qsb) ww9Var.e).b(sw9Var.a, file.length(), file);
                ww9Var.i.post(new kw9(ww9Var, sw9Var, j, file, z));
            }
        }
    }

    @Override
    public final void run() {
        psb psbVar;
        psb psbVar2;
        switch (this.a) {
            case 0:
                a();
                return;
            default:
                ww9 ww9Var = this.b;
                sw9 sw9Var = this.c;
                long j = this.d;
                File file = this.e;
                boolean z = this.f;
                int i = ww9Var.b0;
                if (i != 10 && i != 9) {
                    ww9Var.x(8);
                    ww9Var.m.b("output completed: generation=" + sw9Var.a + ", durationMs=" + j + ", size=" + file.length() + ", hasAudio=" + z);
                    ww9Var.m("completed");
                    dd3 dd3Var = ww9Var.d;
                    long j2 = sw9Var.a;
                    r rVar = (r) dd3Var.b;
                    hw5 hw5Var = rVar.W;
                    if (hw5Var != null) {
                        rVar.W = null;
                        rVar.m0 = true;
                        qsb qsbVar = rVar.U;
                        if (qsbVar == null) {
                            psbVar2 = null;
                        } else {
                            synchronized (qsbVar) {
                                osb osbVar = (osb) qsbVar.c.get(Long.valueOf(j2));
                                if (osbVar != null && !osbVar.e) {
                                    psbVar = new psb(Math.max(osbVar.c, file.length()), osbVar.f, osbVar.g, osbVar.h, osbVar.i);
                                } else {
                                    psbVar = new psb(file.length(), null, null, null, null);
                                }
                            }
                            psbVar2 = psbVar;
                        }
                        wmc i2 = rVar.i(file, j, psbVar2);
                        i2.t = !z;
                        vt6 vt6Var = new vt6(0, file.getAbsolutePath(), 0, true, 0, 0);
                        vt6Var.x = hw5Var.c;
                        vt6Var.y = hw5Var.d;
                        rVar.f.H(vt6Var, i2, hw5Var.a, hw5Var.b, false, hw5Var.e);
                        qsb qsbVar2 = rVar.U;
                        if (qsbVar2 != null) {
                            qsbVar2.d(false);
                        }
                        rVar.U = null;
                        MediaController.y().X(false);
                        if (rVar.b0) {
                            rVar.b0 = false;
                            rVar.Q = null;
                        }
                    }
                    if (ww9Var.H) {
                        ww9Var.s();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public kw9(ww9 ww9Var, sw9 sw9Var, File file, long j, boolean z) {
        this.b = ww9Var;
        this.c = sw9Var;
        this.e = file;
        this.d = j;
        this.f = z;
    }
}
