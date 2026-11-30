package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.r;
public final class ps9 implements Runnable {
    public final byte a = 1;
    public final at9 b;
    public final ws9 c;
    public final long d;
    public final File e;
    public final boolean f;

    public ps9(at9 at9Var, ws9 ws9Var, long j, File file, boolean z) {
        this.b = at9Var;
        this.c = ws9Var;
        this.d = j;
        this.e = file;
        this.f = z;
    }

    private final void a() {
        at9 at9Var = this.b;
        ws9 ws9Var = this.c;
        File file = this.e;
        long j = this.d;
        boolean z = this.f;
        synchronized (at9Var.g) {
            if (!at9Var.I && !ws9Var.d && !ws9Var.e) {
                ws9Var.e = true;
                ((eob) at9Var.e).b(ws9Var.a, file.length(), file);
                at9Var.i.post(new ps9(at9Var, ws9Var, j, file, z));
            }
        }
    }

    @Override
    public final void run() {
        dob dobVar;
        dob dobVar2;
        switch (this.a) {
            case 0:
                a();
                return;
            default:
                at9 at9Var = this.b;
                ws9 ws9Var = this.c;
                long j = this.d;
                File file = this.e;
                boolean z = this.f;
                int i = at9Var.b0;
                if (i != 10 && i != 9) {
                    at9Var.x(8);
                    at9Var.m.b("output completed: generation=" + ws9Var.a + ", durationMs=" + j + ", size=" + file.length() + ", hasAudio=" + z);
                    at9Var.m("completed");
                    bj4 bj4Var = at9Var.d;
                    long j2 = ws9Var.a;
                    r rVar = (r) bj4Var.b;
                    zs5 zs5Var = rVar.W;
                    if (zs5Var != null) {
                        rVar.W = null;
                        rVar.m0 = true;
                        eob eobVar = rVar.U;
                        if (eobVar == null) {
                            dobVar2 = null;
                        } else {
                            synchronized (eobVar) {
                                cob cobVar = (cob) eobVar.c.get(Long.valueOf(j2));
                                if (cobVar != null && !cobVar.e) {
                                    dobVar = new dob(Math.max(cobVar.c, file.length()), cobVar.f, cobVar.g, cobVar.h, cobVar.i);
                                } else {
                                    dobVar = new dob(file.length(), null, null, null, null);
                                }
                            }
                            dobVar2 = dobVar;
                        }
                        nic i2 = rVar.i(file, j, dobVar2);
                        i2.t = !z;
                        uq6 uq6Var = new uq6(0, file.getAbsolutePath(), 0, true, 0, 0);
                        uq6Var.x = zs5Var.c;
                        uq6Var.y = zs5Var.d;
                        rVar.f.F(uq6Var, i2, zs5Var.a, zs5Var.b, false, zs5Var.e);
                        eob eobVar2 = rVar.U;
                        if (eobVar2 != null) {
                            eobVar2.d(false);
                        }
                        rVar.U = null;
                        MediaController.z().b0(false);
                        if (rVar.b0) {
                            rVar.b0 = false;
                            rVar.Q = null;
                        }
                    }
                    if (at9Var.H) {
                        at9Var.s();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public ps9(at9 at9Var, ws9 ws9Var, File file, long j, boolean z) {
        this.b = at9Var;
        this.c = ws9Var;
        this.e = file;
        this.d = j;
        this.f = z;
    }
}
