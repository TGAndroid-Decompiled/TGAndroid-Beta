package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class bu9 extends fc6 {
    public static final ArrayList Z = new ArrayList();
    public static final ArrayList a0 = new ArrayList();
    public jv9 O;
    public boolean P;
    public wt9 Q;
    public long R;
    public long S;
    public long T;
    public iv9 U;
    public au9 V;
    public volatile int W;
    public volatile int X;
    public hc6 Y;

    public static void I(iv9 iv9Var, Runnable runnable) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = Z;
            if (i >= arrayList3.size()) {
                break;
            }
            bu9 bu9Var = (bu9) arrayList3.get(i);
            if (bu9Var.U == iv9Var) {
                bu9Var.V = new au9(bu9Var, iv9Var);
            }
            jv9 jv9Var = bu9Var.O;
            if (jv9Var != null) {
                arrayList.add(jv9Var);
                arrayList2.add(bu9Var.V);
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
        xt9 xt9Var = new xt9(new int[]{size}, runnable, (byte) 0);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((jv9) arrayList.get(i2)).l((iv9) arrayList2.get(i2), xt9Var);
        }
        for (int i3 = 0; i3 < arrayList4.size(); i3++) {
            jv9 jv9Var2 = (jv9) arrayList4.get(i3);
            jv9Var2.getClass();
            if (!jv9Var2.b.post(new cv9(jv9Var2, xt9Var, (byte) 1))) {
                xt9Var.run();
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
                    ed4.b("[LivePlayer] rejoin in " + elapsedRealtime + " ms");
                    wt9 wt9Var = new wt9(this, (byte) 0);
                    this.Q = wt9Var;
                    hl.e3(wt9Var, elapsedRealtime);
                    return;
                }
                J();
            }
        }
    }

    public final void L(iv9 iv9Var) {
        au9 au9Var;
        if (this.U != iv9Var) {
            this.U = iv9Var;
            if (iv9Var != null) {
                au9Var = new au9(this, iv9Var);
            } else {
                au9Var = null;
            }
            this.V = au9Var;
            jv9 jv9Var = this.O;
            if (jv9Var != null) {
                jv9Var.l(au9Var, null);
            }
        }
    }

    @Override
    public final void a() {
        jv9 jv9Var = this.O;
        if (jv9Var != null) {
            jv9Var.b.post(new ht(jv9Var, this.H, (byte) 5));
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
        wt9 wt9Var = this.Q;
        if (wt9Var != null) {
            hl.r(wt9Var);
            this.Q = null;
        }
        this.P = false;
        jv9 jv9Var = this.O;
        if (jv9Var != null) {
            this.O = null;
            this.V = null;
            a0.add(jv9Var);
            yt9 yt9Var = new yt9(jv9Var, (byte) 0);
            if (!jv9Var.b.post(new cv9(jv9Var, yt9Var, (byte) 1))) {
                yt9Var.run();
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
        hl.d3(new fp9(this, tL_error, (byte) 13));
    }

    @Override
    public final void x() {
        K();
    }

    @Override
    public final void y(TLRPC.TL_dataJSON tL_dataJSON, boolean z) {
        hl.d3(new wt9(this, (byte) 1));
    }

    @Override
    public final void z(boolean z) {
        jv9 jv9Var = this.O;
        if (jv9Var != null) {
            jv9Var.k(z);
        }
    }
}
