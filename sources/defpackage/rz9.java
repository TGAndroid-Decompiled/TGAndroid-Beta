package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.r;
public final class rz9 implements Runnable {
    public final byte a = 1;
    public final c0a b;
    public final yz9 c;
    public final long d;
    public final File e;
    public final boolean f;

    public rz9(c0a c0aVar, yz9 yz9Var, long j, File file, boolean z) {
        this.b = c0aVar;
        this.c = yz9Var;
        this.d = j;
        this.e = file;
        this.f = z;
    }

    private final void a() {
        c0a c0aVar = this.b;
        yz9 yz9Var = this.c;
        File file = this.e;
        long j = this.d;
        boolean z = this.f;
        synchronized (c0aVar.g) {
            if (!c0aVar.I && !yz9Var.d && !yz9Var.e) {
                yz9Var.e = true;
                ((vwb) c0aVar.e).b(yz9Var.a, file.length(), file);
                c0aVar.i.post(new rz9(c0aVar, yz9Var, j, file, z));
            }
        }
    }

    @Override
    public final void run() {
        uwb uwbVar;
        uwb uwbVar2;
        switch (this.a) {
            case 0:
                a();
                return;
            default:
                c0a c0aVar = this.b;
                yz9 yz9Var = this.c;
                long j = this.d;
                File file = this.e;
                boolean z = this.f;
                int i = c0aVar.b0;
                if (i != 10 && i != 9) {
                    c0aVar.x(8);
                    c0aVar.m.b("output completed: generation=" + yz9Var.a + ", durationMs=" + j + ", size=" + file.length() + ", hasAudio=" + z);
                    c0aVar.m("completed");
                    pr4 pr4Var = c0aVar.d;
                    long j2 = yz9Var.a;
                    r rVar = (r) pr4Var.b;
                    tx5 tx5Var = rVar.W;
                    if (tx5Var != null) {
                        rVar.W = null;
                        rVar.m0 = true;
                        vwb vwbVar = rVar.U;
                        if (vwbVar == null) {
                            uwbVar2 = null;
                        } else {
                            synchronized (vwbVar) {
                                twb twbVar = (twb) vwbVar.c.get(Long.valueOf(j2));
                                if (twbVar != null && !twbVar.e) {
                                    uwbVar = new uwb(Math.max(twbVar.c, file.length()), twbVar.f, twbVar.g, twbVar.h, twbVar.i);
                                } else {
                                    uwbVar = new uwb(file.length(), null, null, null, null);
                                }
                            }
                            uwbVar2 = uwbVar;
                        }
                        fsc i2 = rVar.i(file, j, uwbVar2);
                        i2.t = !z;
                        xv6 xv6Var = new xv6(0, file.getAbsolutePath(), 0, true, 0, 0);
                        xv6Var.x = tx5Var.c;
                        xv6Var.y = tx5Var.d;
                        rVar.f.G(xv6Var, i2, tx5Var.a, tx5Var.b, false, tx5Var.e);
                        vwb vwbVar2 = rVar.U;
                        if (vwbVar2 != null) {
                            vwbVar2.d(false);
                        }
                        rVar.U = null;
                        MediaController.y().W(false);
                        if (rVar.b0) {
                            rVar.b0 = false;
                            rVar.Q = null;
                        }
                    }
                    if (c0aVar.H) {
                        c0aVar.s();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public rz9(c0a c0aVar, yz9 yz9Var, File file, long j, boolean z) {
        this.b = c0aVar;
        this.c = yz9Var;
        this.e = file;
        this.d = j;
        this.f = z;
    }
}
