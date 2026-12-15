package defpackage;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;
public final class tt6 implements Handler.Callback {
    public final Handler a;
    public final ut6 b;

    public tt6(ut6 ut6Var, ct6 ct6Var) {
        this.b = ut6Var;
        Handler q = pmc.q(this);
        this.a = q;
        ct6Var.u(this, q);
    }

    public final void a(long j) {
        boolean z;
        Surface surface;
        ut6 ut6Var = this.b;
        sgc sgcVar = ut6Var.c1;
        if (this == ut6Var.Q1 && ut6Var.c0 != null) {
            if (j == Long.MAX_VALUE) {
                ut6Var.M0 = true;
                return;
            }
            try {
                ut6Var.I0(j);
                sqc sqcVar = ut6Var.L1;
                if (!sqcVar.equals(sqc.d) && !sqcVar.equals(ut6Var.M1)) {
                    ut6Var.M1 = sqcVar;
                    sgcVar.x(sqcVar);
                }
                ut6Var.O0.e++;
                fpc fpcVar = ut6Var.f1;
                if (fpcVar.e != 3) {
                    z = true;
                } else {
                    z = false;
                }
                fpcVar.e = 3;
                fpcVar.k.getClass();
                fpcVar.g = pmc.T(SystemClock.elapsedRealtime());
                if (z && (surface = ut6Var.v1) != null) {
                    sgcVar.w(surface);
                    ut6Var.y1 = true;
                }
                ut6Var.n0(j);
            } catch (d94 e) {
                ut6Var.N0 = e;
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
        String str = pmc.a;
        a(((i & 4294967295L) << 32) | (i2 & 4294967295L));
        return true;
    }
}
