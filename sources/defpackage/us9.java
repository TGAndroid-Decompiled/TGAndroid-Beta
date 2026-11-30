package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class us9 extends ab6 {
    public static final ArrayList Z = new ArrayList();
    public static final ArrayList a0 = new ArrayList();
    public au9 O;
    public boolean P;
    public ps9 Q;
    public long R;
    public long S;
    public long T;
    public zt9 U;
    public ts9 V;
    public volatile int W;
    public volatile int X;
    public cb6 Y;

    public static void I(zt9 zt9Var, Runnable runnable) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = Z;
            if (i >= arrayList3.size()) {
                break;
            }
            us9 us9Var = (us9) arrayList3.get(i);
            if (us9Var.U == zt9Var) {
                us9Var.V = new ts9(us9Var, zt9Var);
            }
            au9 au9Var = us9Var.O;
            if (au9Var != null) {
                arrayList.add(au9Var);
                arrayList2.add(us9Var.V);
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
        qs9 qs9Var = new qs9(new int[]{size}, runnable, (byte) 0);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((au9) arrayList.get(i2)).l((zt9) arrayList2.get(i2), qs9Var);
        }
        for (int i3 = 0; i3 < arrayList4.size(); i3++) {
            au9 au9Var2 = (au9) arrayList4.get(i3);
            au9Var2.getClass();
            if (!au9Var2.b.post(new tt9(au9Var2, qs9Var, (byte) 1))) {
                qs9Var.run();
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
                    yc4.b("[LivePlayer] rejoin in " + elapsedRealtime + " ms");
                    ps9 ps9Var = new ps9(this, (byte) 0);
                    this.Q = ps9Var;
                    gl.e3(ps9Var, elapsedRealtime);
                    return;
                }
                J();
            }
        }
    }

    public final void L(zt9 zt9Var) {
        ts9 ts9Var;
        if (this.U != zt9Var) {
            this.U = zt9Var;
            if (zt9Var != null) {
                ts9Var = new ts9(this, zt9Var);
            } else {
                ts9Var = null;
            }
            this.V = ts9Var;
            au9 au9Var = this.O;
            if (au9Var != null) {
                au9Var.l(ts9Var, null);
            }
        }
    }

    @Override
    public final void a() {
        au9 au9Var = this.O;
        if (au9Var != null) {
            au9Var.b.post(new ht(au9Var, this.H, (byte) 5));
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
        ps9 ps9Var = this.Q;
        if (ps9Var != null) {
            gl.r(ps9Var);
            this.Q = null;
        }
        this.P = false;
        au9 au9Var = this.O;
        if (au9Var != null) {
            this.O = null;
            this.V = null;
            a0.add(au9Var);
            rs9 rs9Var = new rs9(au9Var, (byte) 0);
            if (!au9Var.b.post(new tt9(au9Var, rs9Var, (byte) 1))) {
                rs9Var.run();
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
        gl.d3(new ep9(this, tL_error, (byte) 12));
    }

    @Override
    public final void x() {
        K();
    }

    @Override
    public final void y(TLRPC.TL_dataJSON tL_dataJSON, boolean z) {
        gl.d3(new ps9(this, (byte) 1));
    }

    @Override
    public final void z(boolean z) {
        au9 au9Var = this.O;
        if (au9Var != null) {
            au9Var.k(z);
        }
    }
}
