package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.r;
public final class nv9 implements Runnable {
    public final byte a = 1;
    public final yv9 b;
    public final uv9 c;
    public final long d;
    public final File e;
    public final boolean f;

    public nv9(yv9 yv9Var, uv9 uv9Var, long j, File file, boolean z) {
        this.b = yv9Var;
        this.c = uv9Var;
        this.d = j;
        this.e = file;
        this.f = z;
    }

    private final void a() {
        yv9 yv9Var = this.b;
        uv9 uv9Var = this.c;
        File file = this.e;
        long j = this.d;
        boolean z = this.f;
        synchronized (yv9Var.g) {
            if (!yv9Var.I && !uv9Var.d && !uv9Var.e) {
                uv9Var.e = true;
                ((srb) yv9Var.e).b(uv9Var.a, file.length(), file);
                yv9Var.i.post(new nv9(yv9Var, uv9Var, j, file, z));
            }
        }
    }

    @Override
    public final void run() {
        rrb rrbVar;
        rrb rrbVar2;
        switch (this.a) {
            case 0:
                a();
                return;
            default:
                yv9 yv9Var = this.b;
                uv9 uv9Var = this.c;
                long j = this.d;
                File file = this.e;
                boolean z = this.f;
                int i = yv9Var.b0;
                if (i != 10 && i != 9) {
                    yv9Var.x(8);
                    yv9Var.m.b("output completed: generation=" + uv9Var.a + ", durationMs=" + j + ", size=" + file.length() + ", hasAudio=" + z);
                    yv9Var.m("completed");
                    yi4 yi4Var = yv9Var.d;
                    long j2 = uv9Var.a;
                    r rVar = (r) yi4Var.b;
                    av5 av5Var = rVar.W;
                    if (av5Var != null) {
                        rVar.W = null;
                        rVar.m0 = true;
                        srb srbVar = rVar.U;
                        if (srbVar == null) {
                            rrbVar2 = null;
                        } else {
                            synchronized (srbVar) {
                                qrb qrbVar = (qrb) srbVar.c.get(Long.valueOf(j2));
                                if (qrbVar != null && !qrbVar.e) {
                                    rrbVar = new rrb(Math.max(qrbVar.c, file.length()), qrbVar.f, qrbVar.g, qrbVar.h, qrbVar.i);
                                } else {
                                    rrbVar = new rrb(file.length(), null, null, null, null);
                                }
                            }
                            rrbVar2 = rrbVar;
                        }
                        emc i2 = rVar.i(file, j, rrbVar2);
                        i2.t = !z;
                        ws6 ws6Var = new ws6(0, file.getAbsolutePath(), 0, true, 0, 0);
                        ws6Var.x = av5Var.c;
                        ws6Var.y = av5Var.d;
                        rVar.f.H(ws6Var, i2, av5Var.a, av5Var.b, false, av5Var.e);
                        srb srbVar2 = rVar.U;
                        if (srbVar2 != null) {
                            srbVar2.d(false);
                        }
                        rVar.U = null;
                        MediaController.z().b0(false);
                        if (rVar.b0) {
                            rVar.b0 = false;
                            rVar.Q = null;
                        }
                    }
                    if (yv9Var.H) {
                        yv9Var.s();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public nv9(yv9 yv9Var, uv9 uv9Var, File file, long j, boolean z) {
        this.b = yv9Var;
        this.c = uv9Var;
        this.e = file;
        this.d = j;
        this.f = z;
    }
}
