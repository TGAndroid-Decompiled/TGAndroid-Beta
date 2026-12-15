package defpackage;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;
public final class st6 implements Handler.Callback {
    public final Handler a;
    public final tt6 b;

    public st6(tt6 tt6Var, bt6 bt6Var) {
        this.b = tt6Var;
        Handler q = nmc.q(this);
        this.a = q;
        bt6Var.u(this, q);
    }

    public final void a(long j) {
        boolean z;
        Surface surface;
        tt6 tt6Var = this.b;
        qgc qgcVar = tt6Var.c1;
        if (this == tt6Var.Q1 && tt6Var.c0 != null) {
            if (j == Long.MAX_VALUE) {
                tt6Var.M0 = true;
                return;
            }
            try {
                tt6Var.I0(j);
                qqc qqcVar = tt6Var.L1;
                if (!qqcVar.equals(qqc.d) && !qqcVar.equals(tt6Var.M1)) {
                    tt6Var.M1 = qqcVar;
                    qgcVar.x(qqcVar);
                }
                tt6Var.O0.e++;
                dpc dpcVar = tt6Var.f1;
                if (dpcVar.e != 3) {
                    z = true;
                } else {
                    z = false;
                }
                dpcVar.e = 3;
                dpcVar.k.getClass();
                dpcVar.g = nmc.T(SystemClock.elapsedRealtime());
                if (z && (surface = tt6Var.v1) != null) {
                    qgcVar.w(surface);
                    tt6Var.y1 = true;
                }
                tt6Var.n0(j);
            } catch (c94 e) {
                tt6Var.N0 = e;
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
        String str = nmc.a;
        a(((i & 4294967295L) << 32) | (i2 & 4294967295L));
        return true;
    }
}
