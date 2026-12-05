package defpackage;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;
public final class lr6 implements Handler.Callback {
    public final Handler a;
    public final mr6 b;

    public lr6(mr6 mr6Var, uq6 uq6Var) {
        this.b = mr6Var;
        Handler q = wjc.q(this);
        this.a = q;
        uq6Var.m(this, q);
    }

    public final void a(long j) {
        boolean z;
        Surface surface;
        mr6 mr6Var = this.b;
        dkb dkbVar = mr6Var.c1;
        if (this == mr6Var.Q1 && mr6Var.c0 != null) {
            if (j == Long.MAX_VALUE) {
                mr6Var.M0 = true;
                return;
            }
            try {
                mr6Var.I0(j);
                ync yncVar = mr6Var.L1;
                if (!yncVar.equals(ync.d) && !yncVar.equals(mr6Var.M1)) {
                    mr6Var.M1 = yncVar;
                    dkbVar.y(yncVar);
                }
                mr6Var.O0.e++;
                kmc kmcVar = mr6Var.f1;
                if (kmcVar.e != 3) {
                    z = true;
                } else {
                    z = false;
                }
                kmcVar.e = 3;
                kmcVar.k.getClass();
                kmcVar.g = wjc.T(SystemClock.elapsedRealtime());
                if (z && (surface = mr6Var.v1) != null) {
                    dkbVar.x(surface);
                    mr6Var.y1 = true;
                }
                mr6Var.n0(j);
            } catch (f84 e) {
                mr6Var.N0 = e;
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
        String str = wjc.a;
        a(((i & 4294967295L) << 32) | (i2 & 4294967295L));
        return true;
    }
}
