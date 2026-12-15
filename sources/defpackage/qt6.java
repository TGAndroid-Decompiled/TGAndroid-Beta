package defpackage;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;
public final class qt6 implements Handler.Callback {
    public final Handler a;
    public final rt6 b;

    public qt6(rt6 rt6Var, zs6 zs6Var) {
        this.b = rt6Var;
        Handler q = gmc.q(this);
        this.a = q;
        zs6Var.u(this, q);
    }

    public final void a(long j) {
        boolean z;
        Surface surface;
        rt6 rt6Var = this.b;
        jgc jgcVar = rt6Var.c1;
        if (this == rt6Var.Q1 && rt6Var.c0 != null) {
            if (j == Long.MAX_VALUE) {
                rt6Var.M0 = true;
                return;
            }
            try {
                rt6Var.I0(j);
                iqc iqcVar = rt6Var.L1;
                if (!iqcVar.equals(iqc.d) && !iqcVar.equals(rt6Var.M1)) {
                    rt6Var.M1 = iqcVar;
                    jgcVar.r(iqcVar);
                }
                rt6Var.O0.e++;
                woc wocVar = rt6Var.f1;
                if (wocVar.e != 3) {
                    z = true;
                } else {
                    z = false;
                }
                wocVar.e = 3;
                wocVar.k.getClass();
                wocVar.g = gmc.T(SystemClock.elapsedRealtime());
                if (z && (surface = rt6Var.v1) != null) {
                    jgcVar.p(surface);
                    rt6Var.y1 = true;
                }
                rt6Var.n0(j);
            } catch (a94 e) {
                rt6Var.N0 = e;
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
        String str = gmc.a;
        a(((i & 4294967295L) << 32) | (i2 & 4294967295L));
        return true;
    }
}
