package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class dv9 extends dd6 {
    public static final ArrayList Z = new ArrayList();
    public static final ArrayList a0 = new ArrayList();
    public lw9 O;
    public boolean P;
    public yu9 Q;
    public long R;
    public long S;
    public long T;
    public kw9 U;
    public cv9 V;
    public volatile int W;
    public volatile int X;
    public fd6 Y;

    public static void I(kw9 kw9Var, Runnable runnable) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = Z;
            if (i >= arrayList3.size()) {
                break;
            }
            dv9 dv9Var = (dv9) arrayList3.get(i);
            if (dv9Var.U == kw9Var) {
                dv9Var.V = new cv9(dv9Var, kw9Var);
            }
            lw9 lw9Var = dv9Var.O;
            if (lw9Var != null) {
                arrayList.add(lw9Var);
                arrayList2.add(dv9Var.V);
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
        zu9 zu9Var = new zu9(new int[]{size}, runnable, (byte) 0);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((lw9) arrayList.get(i2)).l((kw9) arrayList2.get(i2), zu9Var);
        }
        for (int i3 = 0; i3 < arrayList4.size(); i3++) {
            lw9 lw9Var2 = (lw9) arrayList4.get(i3);
            lw9Var2.getClass();
            if (!lw9Var2.b.post(new ew9(lw9Var2, zu9Var, (byte) 1))) {
                zu9Var.run();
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
                    ae4.b("[LivePlayer] rejoin in " + elapsedRealtime + " ms");
                    yu9 yu9Var = new yu9(this, (byte) 0);
                    this.Q = yu9Var;
                    gl.e3(yu9Var, elapsedRealtime);
                    return;
                }
                J();
            }
        }
    }

    public final void L(kw9 kw9Var) {
        cv9 cv9Var;
        if (this.U != kw9Var) {
            this.U = kw9Var;
            if (kw9Var != null) {
                cv9Var = new cv9(this, kw9Var);
            } else {
                cv9Var = null;
            }
            this.V = cv9Var;
            lw9 lw9Var = this.O;
            if (lw9Var != null) {
                lw9Var.l(cv9Var, null);
            }
        }
    }

    @Override
    public final void a() {
        lw9 lw9Var = this.O;
        if (lw9Var != null) {
            lw9Var.b.post(new gt(lw9Var, this.H, (byte) 5));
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
        yu9 yu9Var = this.Q;
        if (yu9Var != null) {
            gl.r(yu9Var);
            this.Q = null;
        }
        this.P = false;
        lw9 lw9Var = this.O;
        if (lw9Var != null) {
            this.O = null;
            this.V = null;
            a0.add(lw9Var);
            av9 av9Var = new av9(lw9Var, (byte) 0);
            if (!lw9Var.b.post(new ew9(lw9Var, av9Var, (byte) 1))) {
                av9Var.run();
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
        gl.d3(new iq9(this, tL_error, (byte) 13));
    }

    @Override
    public final void x() {
        K();
    }

    @Override
    public final void y(TLRPC.TL_dataJSON tL_dataJSON, boolean z) {
        gl.d3(new yu9(this, (byte) 1));
    }

    @Override
    public final void z(boolean z) {
        lw9 lw9Var = this.O;
        if (lw9Var != null) {
            lw9Var.k(z);
        }
    }
}
