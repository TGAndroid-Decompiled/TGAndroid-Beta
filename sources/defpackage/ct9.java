package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ct9 extends wb6 {
    public static final ArrayList Z = new ArrayList();
    public static final ArrayList a0 = new ArrayList();
    public ku9 O;
    public boolean P;
    public xs9 Q;
    public long R;
    public long S;
    public long T;
    public ju9 U;
    public bt9 V;
    public volatile int W;
    public volatile int X;
    public yb6 Y;

    public static void I(ju9 ju9Var, Runnable runnable) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = Z;
            if (i >= arrayList3.size()) {
                break;
            }
            ct9 ct9Var = (ct9) arrayList3.get(i);
            if (ct9Var.U == ju9Var) {
                ct9Var.V = new bt9(ct9Var, ju9Var);
            }
            ku9 ku9Var = ct9Var.O;
            if (ku9Var != null) {
                arrayList.add(ku9Var);
                arrayList2.add(ct9Var.V);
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
        ys9 ys9Var = new ys9(new int[]{size}, runnable, (byte) 0);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((ku9) arrayList.get(i2)).l((ju9) arrayList2.get(i2), ys9Var);
        }
        for (int i3 = 0; i3 < arrayList4.size(); i3++) {
            ku9 ku9Var2 = (ku9) arrayList4.get(i3);
            ku9Var2.getClass();
            if (!ku9Var2.b.post(new du9(ku9Var2, ys9Var, (byte) 1))) {
                ys9Var.run();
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
                    fd4.b("[LivePlayer] rejoin in " + elapsedRealtime + " ms");
                    xs9 xs9Var = new xs9(this, (byte) 0);
                    this.Q = xs9Var;
                    hm.d3(xs9Var, elapsedRealtime);
                    return;
                }
                J();
            }
        }
    }

    public final void L(ju9 ju9Var) {
        bt9 bt9Var;
        if (this.U != ju9Var) {
            this.U = ju9Var;
            if (ju9Var != null) {
                bt9Var = new bt9(this, ju9Var);
            } else {
                bt9Var = null;
            }
            this.V = bt9Var;
            ku9 ku9Var = this.O;
            if (ku9Var != null) {
                ku9Var.l(bt9Var, null);
            }
        }
    }

    @Override
    public final void a() {
        ku9 ku9Var = this.O;
        if (ku9Var != null) {
            ku9Var.b.post(new iu(ku9Var, this.H, (byte) 5));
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
        xs9 xs9Var = this.Q;
        if (xs9Var != null) {
            hm.r(xs9Var);
            this.Q = null;
        }
        this.P = false;
        ku9 ku9Var = this.O;
        if (ku9Var != null) {
            this.O = null;
            this.V = null;
            a0.add(ku9Var);
            zs9 zs9Var = new zs9(ku9Var, (byte) 0);
            if (!ku9Var.b.post(new du9(ku9Var, zs9Var, (byte) 1))) {
                zs9Var.run();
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
        hm.c3(new op9(this, tL_error, (byte) 10));
    }

    @Override
    public final void x() {
        K();
    }

    @Override
    public final void y(TLRPC.TL_dataJSON tL_dataJSON, boolean z) {
        hm.c3(new xs9(this, (byte) 1));
    }

    @Override
    public final void z(boolean z) {
        ku9 ku9Var = this.O;
        if (ku9Var != null) {
            ku9Var.k(z);
        }
    }
}
