package defpackage;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;
public final class vs6 implements Handler.Callback {
    public final Handler a;
    public final ws6 b;

    public vs6(ws6 ws6Var, es6 es6Var) {
        this.b = ws6Var;
        Handler q = nkc.q(this);
        this.a = q;
        es6Var.m(this, q);
    }

    public final void a(long j) {
        boolean z;
        Surface surface;
        ws6 ws6Var = this.b;
        qec qecVar = ws6Var.c1;
        if (this == ws6Var.Q1 && ws6Var.c0 != null) {
            if (j == Long.MAX_VALUE) {
                ws6Var.M0 = true;
                return;
            }
            try {
                ws6Var.I0(j);
                poc pocVar = ws6Var.L1;
                if (!pocVar.equals(poc.d) && !pocVar.equals(ws6Var.M1)) {
                    ws6Var.M1 = pocVar;
                    qecVar.x(pocVar);
                }
                ws6Var.O0.e++;
                cnc cncVar = ws6Var.f1;
                if (cncVar.e != 3) {
                    z = true;
                } else {
                    z = false;
                }
                cncVar.e = 3;
                cncVar.k.getClass();
                cncVar.g = nkc.T(SystemClock.elapsedRealtime());
                if (z && (surface = ws6Var.v1) != null) {
                    qecVar.w(surface);
                    ws6Var.y1 = true;
                }
                ws6Var.n0(j);
            } catch (m84 e) {
                ws6Var.N0 = e;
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
        String str = nkc.a;
        a(((i & 4294967295L) << 32) | (i2 & 4294967295L));
        return true;
    }
}
