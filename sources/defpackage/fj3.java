package defpackage;

import android.graphics.Point;
import android.graphics.RectF;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class fj3 implements Runnable {
    public final byte a = 0;
    public final boolean b;
    public final long c;
    public final boolean d;
    public final ss7 e;
    public final TLObject f;
    public final TLObject h;

    public fj3(jl3 jl3Var, iqb iqbVar, long j, boolean z, s8d s8dVar, boolean z2) {
        this.e = jl3Var;
        this.f = iqbVar;
        this.c = j;
        this.b = z;
        this.h = s8dVar;
        this.d = z2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.h;
        TLObject tLObject2 = this.f;
        ss7 ss7Var = this.e;
        switch (b) {
            case 0:
                jl3 jl3Var = (jl3) ss7Var;
                iqb iqbVar = (iqb) tLObject2;
                s8d s8dVar = (s8d) tLObject;
                long j = this.c;
                boolean z = this.b;
                if (iqbVar != null) {
                    if (gd2.r0(iqbVar)) {
                        jl3Var.getMessagesController().V(0, j, z);
                    } else {
                        jl3Var.getMessagesController().f0(-j, jl3Var.getMessagesController().b2(Long.valueOf(jl3Var.getUserConfig().e())), null, z, z);
                    }
                } else {
                    jl3Var.getMessagesController().V(0, j, z);
                    if (s8dVar != null && s8dVar.bot && this.d) {
                        jl3Var.getMessagesController().u(s8dVar.id);
                    }
                }
                jl3Var.getMessagesController().H(jl3Var.b3);
                return;
            default:
                neb nebVar = (neb) ss7Var;
                e0d e0dVar = (e0d) tLObject2;
                c2c c2cVar = (c2c) tLObject;
                boolean z2 = this.b;
                long j2 = this.c;
                if (!z2) {
                    id6.Q = id6.g(nebVar.b, nebVar.c, e0dVar, j2, e0dVar.id, z2, c2cVar, true, this.d);
                }
                jeb jebVar = nebVar.J;
                if (jebVar != null) {
                    jebVar.f(false);
                }
                nebVar.J = null;
                nebVar.N = false;
                RectF rectF = nebVar.L;
                Point point = pm.q;
                rectF.set(0.0f, 0.0f, point.x, point.y);
                nebVar.K = pm.M(8.0f);
                nebVar.p(true);
                e T = LaunchActivity.T();
                e0dVar.dialogId = j2;
                e0dVar.justUploaded = true;
                T.getOrCreateStoryViewer().J(nebVar.b, e0dVar, null);
                ws7.f(nebVar.c).k(178, Long.valueOf(c2cVar.id));
                return;
        }
    }

    public fj3(neb nebVar, boolean z, e0d e0dVar, long j, c2c c2cVar, boolean z2) {
        this.e = nebVar;
        this.b = z;
        this.f = e0dVar;
        this.c = j;
        this.h = c2cVar;
        this.d = z2;
    }
}
