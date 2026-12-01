package defpackage;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;
public final class fq6 implements Handler.Callback {
    public final Handler a;
    public final gq6 b;

    public fq6(gq6 gq6Var, op6 op6Var) {
        this.b = gq6Var;
        Handler q = ghc.q(this);
        this.a = q;
        op6Var.m(this, q);
    }

    public final void a(long j) {
        boolean z;
        Surface surface;
        gq6 gq6Var = this.b;
        thb thbVar = gq6Var.c1;
        if (this == gq6Var.Q1 && gq6Var.c0 != null) {
            if (j == Long.MAX_VALUE) {
                gq6Var.M0 = true;
                return;
            }
            try {
                gq6Var.I0(j);
                hlc hlcVar = gq6Var.L1;
                if (!hlcVar.equals(hlc.d) && !hlcVar.equals(gq6Var.M1)) {
                    gq6Var.M1 = hlcVar;
                    thbVar.r(hlcVar);
                }
                gq6Var.O0.e++;
                vjc vjcVar = gq6Var.f1;
                if (vjcVar.e != 3) {
                    z = true;
                } else {
                    z = false;
                }
                vjcVar.e = 3;
                vjcVar.k.getClass();
                vjcVar.g = ghc.T(SystemClock.elapsedRealtime());
                if (z && (surface = gq6Var.v1) != null) {
                    thbVar.q(surface);
                    gq6Var.y1 = true;
                }
                gq6Var.n0(j);
            } catch (k74 e) {
                gq6Var.N0 = e;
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
        String str = ghc.a;
        a(((i & 4294967295L) << 32) | (i2 & 4294967295L));
        return true;
    }
}
