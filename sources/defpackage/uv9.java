package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class uv9 extends yd6 {
    public static final ArrayList Z = new ArrayList();
    public static final ArrayList a0 = new ArrayList();
    public bx9 O;
    public boolean P;
    public pv9 Q;
    public long R;
    public long S;
    public long T;
    public ax9 U;
    public tv9 V;
    public volatile int W;
    public volatile int X;
    public ae6 Y;

    public static void I(ax9 ax9Var, Runnable runnable) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = Z;
            if (i >= arrayList3.size()) {
                break;
            }
            uv9 uv9Var = (uv9) arrayList3.get(i);
            if (uv9Var.U == ax9Var) {
                uv9Var.V = new tv9(uv9Var, ax9Var);
            }
            bx9 bx9Var = uv9Var.O;
            if (bx9Var != null) {
                arrayList.add(bx9Var);
                arrayList2.add(uv9Var.V);
            }
            i++;
        }
        ArrayList arrayList4 = new ArrayList(a0);
        int size = arrayList4.size() + arrayList.size();
        if (size == 0) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        qv9 qv9Var = new qv9(new int[]{size}, runnable, (byte) 0);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((bx9) arrayList.get(i2)).l((ax9) arrayList2.get(i2), qv9Var);
        }
        for (int i3 = 0; i3 < arrayList4.size(); i3++) {
            bx9 bx9Var2 = (bx9) arrayList4.get(i3);
            bx9Var2.getClass();
            if (!bx9Var2.b.post(new uw9(bx9Var2, qv9Var, (byte) 1))) {
                qv9Var.run();
            }
        }
    }

    public final void J() {
        long min;
        if (this.w) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.R;
        if (j == 0) {
            min = 4000;
        } else {
            min = Math.min(j << 1, 60000L);
        }
        this.R = min;
        this.S = min + elapsedRealtime;
        this.T = elapsedRealtime;
        n();
    }

    public final void K() {
        if (!this.w) {
            this.P = true;
            if (this.Q == null && !this.F) {
                long elapsedRealtime = this.S - SystemClock.elapsedRealtime();
                if (elapsedRealtime > 0) {
                    ve4.b("[LivePlayer] rejoin in " + elapsedRealtime + " ms");
                    pv9 pv9Var = new pv9(this, (byte) 0);
                    this.Q = pv9Var;
                    pl.f3(pv9Var, elapsedRealtime);
                    return;
                }
                J();
            }
        }
    }

    public final void L(ax9 ax9Var) {
        tv9 tv9Var;
        if (this.U != ax9Var) {
            this.U = ax9Var;
            if (ax9Var != null) {
                tv9Var = new tv9(this, ax9Var);
            } else {
                tv9Var = null;
            }
            this.V = tv9Var;
            bx9 bx9Var = this.O;
            if (bx9Var != null) {
                bx9Var.l(tv9Var, null);
            }
        }
    }

    @Override
    public final void a() {
        bx9 bx9Var = this.O;
        if (bx9Var != null) {
            bx9Var.b.post(new vt(bx9Var, this.H, (byte) 5));
        }
    }

    @Override
    public final void d() {
        L(null);
    }

    @Override
    public final boolean q() {
        return true;
    }

    @Override
    public final void t() {
        pv9 pv9Var = this.Q;
        if (pv9Var != null) {
            pl.r(pv9Var);
            this.Q = null;
        }
        this.P = false;
        bx9 bx9Var = this.O;
        if (bx9Var != null) {
            this.O = null;
            this.V = null;
            a0.add(bx9Var);
            rv9 rv9Var = new rv9(bx9Var, (byte) 0);
            if (!bx9Var.b.post(new uw9(bx9Var, rv9Var, (byte) 1))) {
                rv9Var.run();
            }
        }
        Z.remove(this);
    }

    @Override
    public final void v() {
        if (this.R != 0 && SystemClock.elapsedRealtime() - this.T >= 60000) {
            this.R = 0L;
            this.S = 0L;
        }
    }

    @Override
    public final void w(TLRPC.TL_error tL_error) {
        pl.e3(new zo9(this, tL_error, (byte) 14));
    }

    @Override
    public final void x() {
        K();
    }

    @Override
    public final void y(TLRPC.TL_dataJSON tL_dataJSON, boolean z) {
        pl.e3(new pv9(this, (byte) 1));
    }

    @Override
    public final void z(boolean z) {
        bx9 bx9Var = this.O;
        if (bx9Var != null) {
            bx9Var.k(z);
        }
    }
}
