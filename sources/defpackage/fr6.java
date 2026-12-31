package defpackage;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;
public final class fr6 implements Handler.Callback {
    public final Handler a;
    public final gr6 b;

    public fr6(gr6 gr6Var, oq6 oq6Var) {
        this.b = gr6Var;
        Handler r = pjf.r(this);
        this.a = r;
        oq6Var.m(this, r);
    }

    public final void a(long j) {
        boolean z;
        Surface surface;
        gr6 gr6Var = this.b;
        xc9 xc9Var = gr6Var.f1;
        if (this == gr6Var.T1 && gr6Var.f0 != null) {
            if (j == Long.MAX_VALUE) {
                gr6Var.P0 = true;
                return;
            }
            try {
                gr6Var.I0(j);
                dpf dpfVar = gr6Var.O1;
                if (!dpfVar.equals(dpf.d) && !dpfVar.equals(gr6Var.P1)) {
                    gr6Var.P1 = dpfVar;
                    xc9Var.U(dpfVar);
                }
                gr6Var.R0.e++;
                umf umfVar = gr6Var.i1;
                if (umfVar.e != 3) {
                    z = true;
                } else {
                    z = false;
                }
                umfVar.e = 3;
                umfVar.k.getClass();
                umfVar.g = pjf.X(SystemClock.elapsedRealtime());
                if (z && (surface = gr6Var.y1) != null) {
                    xc9Var.S(surface);
                    gr6Var.B1 = true;
                }
                gr6Var.n0(j);
            } catch (n74 e) {
                gr6Var.Q0 = e;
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
        String str = pjf.a;
        a(((i & 4294967295L) << 32) | (i2 & 4294967295L));
        return true;
    }
}
