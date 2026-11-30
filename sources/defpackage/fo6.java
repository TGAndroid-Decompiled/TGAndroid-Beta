package defpackage;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;
public final class fo6 implements Handler.Callback {
    public final Handler a;
    public final go6 b;

    public fo6(go6 go6Var, on6 on6Var) {
        this.b = go6Var;
        Handler q = xec.q(this);
        this.a = q;
        on6Var.m(this, q);
    }

    public final void a(long j) {
        boolean z;
        Surface surface;
        go6 go6Var = this.b;
        z9b z9bVar = go6Var.c1;
        if (this == go6Var.Q1 && go6Var.c0 != null) {
            if (j == Long.MAX_VALUE) {
                go6Var.M0 = true;
                return;
            }
            try {
                go6Var.I0(j);
                xic xicVar = go6Var.L1;
                if (!xicVar.equals(xic.d) && !xicVar.equals(go6Var.M1)) {
                    go6Var.M1 = xicVar;
                    z9bVar.t(xicVar);
                }
                go6Var.O0.e++;
                lhc lhcVar = go6Var.f1;
                if (lhcVar.e != 3) {
                    z = true;
                } else {
                    z = false;
                }
                lhcVar.e = 3;
                lhcVar.k.getClass();
                lhcVar.g = xec.T(SystemClock.elapsedRealtime());
                if (z && (surface = go6Var.v1) != null) {
                    z9bVar.s(surface);
                    go6Var.y1 = true;
                }
                go6Var.n0(j);
            } catch (n64 e) {
                go6Var.N0 = e;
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
        String str = xec.a;
        a(((i & 4294967295L) << 32) | (i2 & 4294967295L));
        return true;
    }
}
