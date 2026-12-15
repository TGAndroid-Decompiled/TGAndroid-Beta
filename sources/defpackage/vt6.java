package defpackage;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;
public final class vt6 implements Handler.Callback {
    public final Handler a;
    public final wt6 b;

    public vt6(wt6 wt6Var, et6 et6Var) {
        this.b = wt6Var;
        Handler q = smc.q(this);
        this.a = q;
        et6Var.u(this, q);
    }

    public final void a(long j) {
        boolean z;
        Surface surface;
        wt6 wt6Var = this.b;
        ugc ugcVar = wt6Var.c1;
        if (this == wt6Var.Q1 && wt6Var.c0 != null) {
            if (j == Long.MAX_VALUE) {
                wt6Var.M0 = true;
                return;
            }
            try {
                wt6Var.I0(j);
                uqc uqcVar = wt6Var.L1;
                if (!uqcVar.equals(uqc.d) && !uqcVar.equals(wt6Var.M1)) {
                    wt6Var.M1 = uqcVar;
                    ugcVar.x(uqcVar);
                }
                wt6Var.O0.e++;
                hpc hpcVar = wt6Var.f1;
                if (hpcVar.e != 3) {
                    z = true;
                } else {
                    z = false;
                }
                hpcVar.e = 3;
                hpcVar.k.getClass();
                hpcVar.g = smc.T(SystemClock.elapsedRealtime());
                if (z && (surface = wt6Var.v1) != null) {
                    ugcVar.w(surface);
                    wt6Var.y1 = true;
                }
                wt6Var.n0(j);
            } catch (d94 e) {
                wt6Var.N0 = e;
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
        String str = smc.a;
        a(((i & 4294967295L) << 32) | (i2 & 4294967295L));
        return true;
    }
}
