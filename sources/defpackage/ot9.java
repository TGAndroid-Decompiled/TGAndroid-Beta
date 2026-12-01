package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.r;
public final class ot9 implements Runnable {
    public final byte a = 1;
    public final zt9 b;
    public final vt9 c;
    public final long d;
    public final File e;
    public final boolean f;

    public ot9(zt9 zt9Var, vt9 vt9Var, long j, File file, boolean z) {
        this.b = zt9Var;
        this.c = vt9Var;
        this.d = j;
        this.e = file;
        this.f = z;
    }

    private final void a() {
        zt9 zt9Var = this.b;
        vt9 vt9Var = this.c;
        File file = this.e;
        long j = this.d;
        boolean z = this.f;
        synchronized (zt9Var.g) {
            if (!zt9Var.I && !vt9Var.d && !vt9Var.e) {
                vt9Var.e = true;
                ((hpb) zt9Var.e).b(vt9Var.a, file.length(), file);
                zt9Var.i.post(new ot9(zt9Var, vt9Var, j, file, z));
            }
        }
    }

    @Override
    public final void run() {
        gpb gpbVar;
        gpb gpbVar2;
        switch (this.a) {
            case 0:
                a();
                return;
            default:
                zt9 zt9Var = this.b;
                vt9 vt9Var = this.c;
                long j = this.d;
                File file = this.e;
                boolean z = this.f;
                int i = zt9Var.b0;
                if (i != 10 && i != 9) {
                    zt9Var.x(8);
                    zt9Var.m.b("output completed: generation=" + vt9Var.a + ", durationMs=" + j + ", size=" + file.length() + ", hasAudio=" + z);
                    zt9Var.m("completed");
                    th4 th4Var = zt9Var.d;
                    long j2 = vt9Var.a;
                    r rVar = (r) th4Var.b;
                    wt5 wt5Var = rVar.W;
                    if (wt5Var != null) {
                        rVar.W = null;
                        rVar.m0 = true;
                        hpb hpbVar = rVar.U;
                        if (hpbVar == null) {
                            gpbVar2 = null;
                        } else {
                            synchronized (hpbVar) {
                                fpb fpbVar = (fpb) hpbVar.c.get(Long.valueOf(j2));
                                if (fpbVar != null && !fpbVar.e) {
                                    gpbVar = new gpb(Math.max(fpbVar.c, file.length()), fpbVar.f, fpbVar.g, fpbVar.h, fpbVar.i);
                                } else {
                                    gpbVar = new gpb(file.length(), null, null, null, null);
                                }
                            }
                            gpbVar2 = gpbVar;
                        }
                        pjc i2 = rVar.i(file, j, gpbVar2);
                        i2.t = !z;
                        rr6 rr6Var = new rr6(0, file.getAbsolutePath(), 0, true, 0, 0);
                        rr6Var.x = wt5Var.c;
                        rr6Var.y = wt5Var.d;
                        rVar.f.G(rr6Var, i2, wt5Var.a, wt5Var.b, false, wt5Var.e);
                        hpb hpbVar2 = rVar.U;
                        if (hpbVar2 != null) {
                            hpbVar2.d(false);
                        }
                        rVar.U = null;
                        MediaController.z().b0(false);
                        if (rVar.b0) {
                            rVar.b0 = false;
                            rVar.Q = null;
                        }
                    }
                    if (zt9Var.H) {
                        zt9Var.s();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public ot9(zt9 zt9Var, vt9 vt9Var, File file, long j, boolean z) {
        this.b = zt9Var;
        this.c = vt9Var;
        this.e = file;
        this.d = j;
        this.f = z;
    }
}
