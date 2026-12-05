package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class cx9 extends ie6 {
    public static final ArrayList Z = new ArrayList();
    public static final ArrayList a0 = new ArrayList();
    public jy9 O;
    public boolean P;
    public ww9 Q;
    public long R;
    public long S;
    public long T;
    public iy9 U;
    public bx9 V;
    public volatile int W;
    public volatile int X;
    public ke6 Y;

    public static void I(iy9 iy9Var, Runnable runnable) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = Z;
            if (i >= arrayList3.size()) {
                break;
            }
            cx9 cx9Var = (cx9) arrayList3.get(i);
            if (cx9Var.U == iy9Var) {
                cx9Var.V = new bx9(cx9Var, iy9Var);
            }
            jy9 jy9Var = cx9Var.O;
            if (jy9Var != null) {
                arrayList.add(jy9Var);
                arrayList2.add(cx9Var.V);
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
        xw9 xw9Var = new xw9(new int[]{size}, runnable, (byte) 0);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((jy9) arrayList.get(i2)).l((iy9) arrayList2.get(i2), xw9Var);
        }
        for (int i3 = 0; i3 < arrayList4.size(); i3++) {
            jy9 jy9Var2 = (jy9) arrayList4.get(i3);
            jy9Var2.getClass();
            if (!jy9Var2.b.post(new cy9(jy9Var2, xw9Var, (byte) 1))) {
                xw9Var.run();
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
                    ef4.b("[LivePlayer] rejoin in " + elapsedRealtime + " ms");
                    ww9 ww9Var = new ww9(this, (byte) 0);
                    this.Q = ww9Var;
                    pl.f3(ww9Var, elapsedRealtime);
                    return;
                }
                J();
            }
        }
    }

    public final void L(iy9 iy9Var) {
        bx9 bx9Var;
        if (this.U != iy9Var) {
            this.U = iy9Var;
            if (iy9Var != null) {
                bx9Var = new bx9(this, iy9Var);
            } else {
                bx9Var = null;
            }
            this.V = bx9Var;
            jy9 jy9Var = this.O;
            if (jy9Var != null) {
                jy9Var.l(bx9Var, null);
            }
        }
    }

    @Override
    public final void a() {
        jy9 jy9Var = this.O;
        if (jy9Var != null) {
            jy9Var.b.post(new vt(jy9Var, this.H, (byte) 5));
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
        ww9 ww9Var = this.Q;
        if (ww9Var != null) {
            pl.r(ww9Var);
            this.Q = null;
        }
        this.P = false;
        jy9 jy9Var = this.O;
        if (jy9Var != null) {
            this.O = null;
            this.V = null;
            a0.add(jy9Var);
            yw9 yw9Var = new yw9(jy9Var, (byte) 0);
            if (!jy9Var.b.post(new cy9(jy9Var, yw9Var, (byte) 1))) {
                yw9Var.run();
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
        pl.e3(new hi9(this, tL_error, (byte) 24));
    }

    @Override
    public final void x() {
        K();
    }

    @Override
    public final void y(TLRPC.TL_dataJSON tL_dataJSON, boolean z) {
        pl.e3(new ww9(this, (byte) 1));
    }

    @Override
    public final void z(boolean z) {
        jy9 jy9Var = this.O;
        if (jy9Var != null) {
            jy9Var.k(z);
        }
    }
}
