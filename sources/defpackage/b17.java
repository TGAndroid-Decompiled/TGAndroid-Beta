package defpackage;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;
public final class b17 implements Handler.Callback {
    public final Handler a;
    public final c17 b;

    public b17(c17 c17Var, k07 k07Var) {
        this.b = c17Var;
        Handler r = ayc.r(this);
        this.a = r;
        k07Var.p(this, r);
    }

    public final void a(long j) {
        boolean z;
        Surface surface;
        c17 c17Var = this.b;
        s8b s8bVar = c17Var.f1;
        if (this == c17Var.T1 && c17Var.f0 != null) {
            if (j == Long.MAX_VALUE) {
                c17Var.P0 = true;
                return;
            }
            try {
                c17Var.I0(j);
                l3d l3dVar = c17Var.O1;
                if (!l3dVar.equals(l3d.d) && !l3dVar.equals(c17Var.P1)) {
                    c17Var.P1 = l3dVar;
                    s8bVar.F(l3dVar);
                }
                c17Var.R0.e++;
                f1d f1dVar = c17Var.i1;
                if (f1dVar.e != 3) {
                    z = true;
                } else {
                    z = false;
                }
                f1dVar.e = 3;
                f1dVar.k.getClass();
                f1dVar.g = ayc.X(SystemClock.elapsedRealtime());
                if (z && (surface = c17Var.y1) != null) {
                    s8bVar.D(surface);
                    c17Var.B1 = true;
                }
                c17Var.n0(j);
            } catch (jd4 e) {
                c17Var.Q0 = e;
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
        String str = ayc.a;
        a(((i & 4294967295L) << 32) | (i2 & 4294967295L));
        return true;
    }
}
