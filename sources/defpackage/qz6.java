package defpackage;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;
public final class qz6 implements Handler.Callback {
    public final Handler a;
    public final rz6 b;

    public qz6(rz6 rz6Var, zy6 zy6Var) {
        this.b = rz6Var;
        Handler r = ovc.r(this);
        this.a = r;
        zy6Var.q(this, r);
    }

    public final void a(long j) {
        boolean z;
        Surface surface;
        rz6 rz6Var = this.b;
        iga igaVar = rz6Var.f1;
        if (this == rz6Var.T1 && rz6Var.f0 != null) {
            if (j == Long.MAX_VALUE) {
                rz6Var.P0 = true;
                return;
            }
            try {
                rz6Var.I0(j);
                b1d b1dVar = rz6Var.O1;
                if (!b1dVar.equals(b1d.d) && !b1dVar.equals(rz6Var.P1)) {
                    rz6Var.P1 = b1dVar;
                    igaVar.M(b1dVar);
                }
                rz6Var.R0.e++;
                uyc uycVar = rz6Var.i1;
                if (uycVar.e != 3) {
                    z = true;
                } else {
                    z = false;
                }
                uycVar.e = 3;
                uycVar.k.getClass();
                uycVar.g = ovc.X(SystemClock.elapsedRealtime());
                if (z && (surface = rz6Var.y1) != null) {
                    igaVar.J(surface);
                    rz6Var.B1 = true;
                }
                rz6Var.n0(j);
            } catch (dc4 e) {
                rz6Var.Q0 = e;
            }
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        int i = message.arg1;
        int i2 = message.arg2;
        String str = ovc.a;
        a(((i & 4294967295L) << 32) | (i2 & 4294967295L));
        return true;
    }
}
