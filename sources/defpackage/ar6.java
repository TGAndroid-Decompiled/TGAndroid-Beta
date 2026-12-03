package defpackage;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;
public final class ar6 implements Handler.Callback {
    public final Handler a;
    public final br6 b;

    public ar6(br6 br6Var, jq6 jq6Var) {
        this.b = br6Var;
        Handler q = hic.q(this);
        this.a = q;
        jq6Var.m(this, q);
    }

    public final void a(long j) {
        boolean z;
        Surface surface;
        br6 br6Var = this.b;
        qib qibVar = br6Var.c1;
        if (this == br6Var.Q1 && br6Var.c0 != null) {
            if (j == Long.MAX_VALUE) {
                br6Var.M0 = true;
                return;
            }
            try {
                br6Var.I0(j);
                imc imcVar = br6Var.L1;
                if (!imcVar.equals(imc.d) && !imcVar.equals(br6Var.M1)) {
                    br6Var.M1 = imcVar;
                    qibVar.u(imcVar);
                }
                br6Var.O0.e++;
                wkc wkcVar = br6Var.f1;
                if (wkcVar.e != 3) {
                    z = true;
                } else {
                    z = false;
                }
                wkcVar.e = 3;
                wkcVar.k.getClass();
                wkcVar.g = hic.T(SystemClock.elapsedRealtime());
                if (z && (surface = br6Var.v1) != null) {
                    qibVar.t(surface);
                    br6Var.y1 = true;
                }
                br6Var.n0(j);
            } catch (g84 e) {
                br6Var.N0 = e;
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
        String str = hic.a;
        a(((i & 4294967295L) << 32) | (i2 & 4294967295L));
        return true;
    }
}
