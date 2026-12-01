package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ev9 extends cd6 {
    public static final ArrayList Z = new ArrayList();
    public static final ArrayList a0 = new ArrayList();
    public mw9 O;
    public boolean P;
    public zu9 Q;
    public long R;
    public long S;
    public long T;
    public lw9 U;
    public dv9 V;
    public volatile int W;
    public volatile int X;
    public ed6 Y;

    public static void I(lw9 lw9Var, Runnable runnable) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = Z;
            if (i >= arrayList3.size()) {
                break;
            }
            ev9 ev9Var = (ev9) arrayList3.get(i);
            if (ev9Var.U == lw9Var) {
                ev9Var.V = new dv9(ev9Var, lw9Var);
            }
            mw9 mw9Var = ev9Var.O;
            if (mw9Var != null) {
                arrayList.add(mw9Var);
                arrayList2.add(ev9Var.V);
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
        av9 av9Var = new av9(new int[]{size}, runnable, (byte) 0);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((mw9) arrayList.get(i2)).l((lw9) arrayList2.get(i2), av9Var);
        }
        for (int i3 = 0; i3 < arrayList4.size(); i3++) {
            mw9 mw9Var2 = (mw9) arrayList4.get(i3);
            mw9Var2.getClass();
            if (!mw9Var2.b.post(new fw9(mw9Var2, av9Var, (byte) 1))) {
                av9Var.run();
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
                    zd4.b("[LivePlayer] rejoin in " + elapsedRealtime + " ms");
                    zu9 zu9Var = new zu9(this, (byte) 0);
                    this.Q = zu9Var;
                    gl.e3(zu9Var, elapsedRealtime);
                    return;
                }
                J();
            }
        }
    }

    public final void L(lw9 lw9Var) {
        dv9 dv9Var;
        if (this.U != lw9Var) {
            this.U = lw9Var;
            if (lw9Var != null) {
                dv9Var = new dv9(this, lw9Var);
            } else {
                dv9Var = null;
            }
            this.V = dv9Var;
            mw9 mw9Var = this.O;
            if (mw9Var != null) {
                mw9Var.l(dv9Var, null);
            }
        }
    }

    @Override
    public final void a() {
        mw9 mw9Var = this.O;
        if (mw9Var != null) {
            mw9Var.b.post(new gt(mw9Var, this.H, (byte) 5));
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
        zu9 zu9Var = this.Q;
        if (zu9Var != null) {
            gl.r(zu9Var);
            this.Q = null;
        }
        this.P = false;
        mw9 mw9Var = this.O;
        if (mw9Var != null) {
            this.O = null;
            this.V = null;
            a0.add(mw9Var);
            bv9 bv9Var = new bv9(mw9Var, (byte) 0);
            if (!mw9Var.b.post(new fw9(mw9Var, bv9Var, (byte) 1))) {
                bv9Var.run();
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
        gl.d3(new ko9(this, tL_error, (byte) 14));
    }

    @Override
    public final void x() {
        K();
    }

    @Override
    public final void y(TLRPC.TL_dataJSON tL_dataJSON, boolean z) {
        gl.d3(new zu9(this, (byte) 1));
    }

    @Override
    public final void z(boolean z) {
        mw9 mw9Var = this.O;
        if (mw9Var != null) {
            mw9Var.k(z);
        }
    }
}
