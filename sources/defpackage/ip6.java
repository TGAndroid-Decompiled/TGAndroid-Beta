package defpackage;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;
public final class ip6 implements Handler.Callback {
    public final Handler a;
    public final jp6 b;

    public ip6(jp6 jp6Var, qo6 qo6Var) {
        this.b = jp6Var;
        Handler q = egc.q(this);
        this.a = q;
        qo6Var.m(this, q);
    }

    public final void a(long j) {
        boolean z;
        Surface surface;
        jp6 jp6Var = this.b;
        gbb gbbVar = jp6Var.c1;
        if (this == jp6Var.Q1 && jp6Var.c0 != null) {
            if (j == Long.MAX_VALUE) {
                jp6Var.M0 = true;
                return;
            }
            try {
                jp6Var.I0(j);
                fkc fkcVar = jp6Var.L1;
                if (!fkcVar.equals(fkc.d) && !fkcVar.equals(jp6Var.M1)) {
                    jp6Var.M1 = fkcVar;
                    gbbVar.t(fkcVar);
                }
                jp6Var.O0.e++;
                tic ticVar = jp6Var.f1;
                if (ticVar.e != 3) {
                    z = true;
                } else {
                    z = false;
                }
                ticVar.e = 3;
                ticVar.k.getClass();
                ticVar.g = egc.T(SystemClock.elapsedRealtime());
                if (z && (surface = jp6Var.v1) != null) {
                    gbbVar.s(surface);
                    jp6Var.y1 = true;
                }
                jp6Var.n0(j);
            } catch (p64 e) {
                jp6Var.N0 = e;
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
        String str = egc.a;
        a(((i & 4294967295L) << 32) | (i2 & 4294967295L));
        return true;
    }
}
