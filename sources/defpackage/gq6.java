package defpackage;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;
public final class gq6 implements Handler.Callback {
    public final Handler a;
    public final hq6 b;

    public gq6(hq6 hq6Var, pp6 pp6Var) {
        this.b = hq6Var;
        Handler q = jhc.q(this);
        this.a = q;
        pp6Var.m(this, q);
    }

    public final void a(long j) {
        boolean z;
        Surface surface;
        hq6 hq6Var = this.b;
        whb whbVar = hq6Var.c1;
        if (this == hq6Var.Q1 && hq6Var.c0 != null) {
            if (j == Long.MAX_VALUE) {
                hq6Var.M0 = true;
                return;
            }
            try {
                hq6Var.I0(j);
                klc klcVar = hq6Var.L1;
                if (!klcVar.equals(klc.d) && !klcVar.equals(hq6Var.M1)) {
                    hq6Var.M1 = klcVar;
                    whbVar.r(klcVar);
                }
                hq6Var.O0.e++;
                yjc yjcVar = hq6Var.f1;
                if (yjcVar.e != 3) {
                    z = true;
                } else {
                    z = false;
                }
                yjcVar.e = 3;
                yjcVar.k.getClass();
                yjcVar.g = jhc.T(SystemClock.elapsedRealtime());
                if (z && (surface = hq6Var.v1) != null) {
                    whbVar.q(surface);
                    hq6Var.y1 = true;
                }
                hq6Var.n0(j);
            } catch (l74 e) {
                hq6Var.N0 = e;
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
        String str = jhc.a;
        a(((i & 4294967295L) << 32) | (i2 & 4294967295L));
        return true;
    }
}
