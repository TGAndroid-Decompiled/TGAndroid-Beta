package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class av9 extends cd6 {
    public static final ArrayList Z = new ArrayList();
    public static final ArrayList a0 = new ArrayList();
    public iw9 O;
    public boolean P;
    public vu9 Q;
    public long R;
    public long S;
    public long T;
    public hw9 U;
    public zu9 V;
    public volatile int W;
    public volatile int X;
    public ed6 Y;

    public static void I(hw9 hw9Var, Runnable runnable) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = Z;
            if (i >= arrayList3.size()) {
                break;
            }
            av9 av9Var = (av9) arrayList3.get(i);
            if (av9Var.U == hw9Var) {
                av9Var.V = new zu9(av9Var, hw9Var);
            }
            iw9 iw9Var = av9Var.O;
            if (iw9Var != null) {
                arrayList.add(iw9Var);
                arrayList2.add(av9Var.V);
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
        wu9 wu9Var = new wu9(new int[]{size}, runnable, (byte) 0);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((iw9) arrayList.get(i2)).l((hw9) arrayList2.get(i2), wu9Var);
        }
        for (int i3 = 0; i3 < arrayList4.size(); i3++) {
            iw9 iw9Var2 = (iw9) arrayList4.get(i3);
            iw9Var2.getClass();
            if (!iw9Var2.b.post(new bw9(iw9Var2, wu9Var, (byte) 1))) {
                wu9Var.run();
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
                    vu9 vu9Var = new vu9(this, (byte) 0);
                    this.Q = vu9Var;
                    gl.e3(vu9Var, elapsedRealtime);
                    return;
                }
                J();
            }
        }
    }

    public final void L(hw9 hw9Var) {
        zu9 zu9Var;
        if (this.U != hw9Var) {
            this.U = hw9Var;
            if (hw9Var != null) {
                zu9Var = new zu9(this, hw9Var);
            } else {
                zu9Var = null;
            }
            this.V = zu9Var;
            iw9 iw9Var = this.O;
            if (iw9Var != null) {
                iw9Var.l(zu9Var, null);
            }
        }
    }

    @Override
    public final void a() {
        iw9 iw9Var = this.O;
        if (iw9Var != null) {
            iw9Var.b.post(new gt(iw9Var, this.H, (byte) 5));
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
        vu9 vu9Var = this.Q;
        if (vu9Var != null) {
            gl.r(vu9Var);
            this.Q = null;
        }
        this.P = false;
        iw9 iw9Var = this.O;
        if (iw9Var != null) {
            this.O = null;
            this.V = null;
            a0.add(iw9Var);
            xu9 xu9Var = new xu9(iw9Var, (byte) 0);
            if (!iw9Var.b.post(new bw9(iw9Var, xu9Var, (byte) 1))) {
                xu9Var.run();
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
        gl.d3(new fq9(this, tL_error, (byte) 13));
    }

    @Override
    public final void x() {
        K();
    }

    @Override
    public final void y(TLRPC.TL_dataJSON tL_dataJSON, boolean z) {
        gl.d3(new vu9(this, (byte) 1));
    }

    @Override
    public final void z(boolean z) {
        iw9 iw9Var = this.O;
        if (iw9Var != null) {
            iw9Var.k(z);
        }
    }
}
