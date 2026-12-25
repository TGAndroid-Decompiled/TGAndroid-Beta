package defpackage;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;
public final class m07 implements Handler.Callback {
    public final Handler a;
    public final n07 b;

    public m07(n07 n07Var, vz6 vz6Var) {
        this.b = n07Var;
        Handler r = swc.r(this);
        this.a = r;
        vz6Var.p(this, r);
    }

    public final void a(long j) {
        boolean z;
        Surface surface;
        n07 n07Var = this.b;
        t7b t7bVar = n07Var.f1;
        if (this == n07Var.T1 && n07Var.f0 != null) {
            if (j == Long.MAX_VALUE) {
                n07Var.P0 = true;
                return;
            }
            try {
                n07Var.I0(j);
                a2d a2dVar = n07Var.O1;
                if (!a2dVar.equals(a2d.d) && !a2dVar.equals(n07Var.P1)) {
                    n07Var.P1 = a2dVar;
                    t7bVar.F(a2dVar);
                }
                n07Var.R0.e++;
                tzc tzcVar = n07Var.i1;
                if (tzcVar.e != 3) {
                    z = true;
                } else {
                    z = false;
                }
                tzcVar.e = 3;
                tzcVar.k.getClass();
                tzcVar.g = swc.X(SystemClock.elapsedRealtime());
                if (z && (surface = n07Var.y1) != null) {
                    t7bVar.D(surface);
                    n07Var.B1 = true;
                }
                n07Var.n0(j);
            } catch (hd4 e) {
                n07Var.Q0 = e;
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
        String str = swc.a;
        a(((i & 4294967295L) << 32) | (i2 & 4294967295L));
        return true;
    }
}
