package defpackage;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;
public final class t07 implements Handler.Callback {
    public final Handler a;
    public final u07 b;

    public t07(u07 u07Var, c07 c07Var) {
        this.b = u07Var;
        Handler r = ghe.r(this);
        this.a = r;
        c07Var.s(this, r);
    }

    public final void a(long j) {
        boolean z;
        Surface surface;
        u07 u07Var = this.b;
        l8b l8bVar = u07Var.f1;
        if (this == u07Var.T1 && u07Var.f0 != null) {
            if (j == Long.MAX_VALUE) {
                u07Var.P0 = true;
                return;
            }
            try {
                u07Var.I0(j);
                rme rmeVar = u07Var.O1;
                if (!rmeVar.equals(rme.d) && !rmeVar.equals(u07Var.P1)) {
                    u07Var.P1 = rmeVar;
                    l8bVar.E(rmeVar);
                }
                u07Var.R0.e++;
                kke kkeVar = u07Var.i1;
                if (kkeVar.e != 3) {
                    z = true;
                } else {
                    z = false;
                }
                kkeVar.e = 3;
                kkeVar.k.getClass();
                kkeVar.g = ghe.X(SystemClock.elapsedRealtime());
                if (z && (surface = u07Var.y1) != null) {
                    l8bVar.C(surface);
                    u07Var.B1 = true;
                }
                u07Var.n0(j);
            } catch (cd4 e) {
                u07Var.Q0 = e;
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
        String str = ghe.a;
        a(((i & 4294967295L) << 32) | (i2 & 4294967295L));
        return true;
    }
}
