package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class iz9 extends pg6 {
    public static final ArrayList Z = new ArrayList();
    public static final ArrayList a0 = new ArrayList();
    public o0a O;
    public boolean P;
    public dz9 Q;
    public long R;
    public long S;
    public long T;
    public n0a U;
    public hz9 V;
    public volatile int W;
    public volatile int X;
    public rg6 Y;

    public static void I(n0a n0aVar, Runnable runnable) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = Z;
            if (i >= arrayList3.size()) {
                break;
            }
            iz9 iz9Var = (iz9) arrayList3.get(i);
            if (iz9Var.U == n0aVar) {
                iz9Var.V = new hz9(iz9Var, n0aVar);
            }
            o0a o0aVar = iz9Var.O;
            if (o0aVar != null) {
                arrayList.add(o0aVar);
                arrayList2.add(iz9Var.V);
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
        ez9 ez9Var = new ez9(new int[]{size}, runnable, (byte) 0);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((o0a) arrayList.get(i2)).l((n0a) arrayList2.get(i2), ez9Var);
        }
        for (int i3 = 0; i3 < arrayList4.size(); i3++) {
            o0a o0aVar2 = (o0a) arrayList4.get(i3);
            o0aVar2.getClass();
            if (!o0aVar2.b.post(new h0a(o0aVar2, ez9Var, (byte) 1))) {
                ez9Var.run();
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
                    bg4.b("[LivePlayer] rejoin in " + elapsedRealtime + " ms");
                    dz9 dz9Var = new dz9(this, (byte) 0);
                    this.Q = dz9Var;
                    bm.g3(dz9Var, elapsedRealtime);
                    return;
                }
                J();
            }
        }
    }

    public final void L(n0a n0aVar) {
        hz9 hz9Var;
        if (this.U != n0aVar) {
            this.U = n0aVar;
            if (n0aVar != null) {
                hz9Var = new hz9(this, n0aVar);
            } else {
                hz9Var = null;
            }
            this.V = hz9Var;
            o0a o0aVar = this.O;
            if (o0aVar != null) {
                o0aVar.l(hz9Var, null);
            }
        }
    }

    @Override
    public final void a() {
        o0a o0aVar = this.O;
        if (o0aVar != null) {
            o0aVar.b.post(new gu(o0aVar, this.H, (byte) 5));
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
        dz9 dz9Var = this.Q;
        if (dz9Var != null) {
            bm.r(dz9Var);
            this.Q = null;
        }
        this.P = false;
        o0a o0aVar = this.O;
        if (o0aVar != null) {
            this.O = null;
            this.V = null;
            a0.add(o0aVar);
            fz9 fz9Var = new fz9(o0aVar, (byte) 0);
            if (!o0aVar.b.post(new h0a(o0aVar, fz9Var, (byte) 1))) {
                fz9Var.run();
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
        bm.f3(new ty9(this, tL_error, (byte) 3));
    }

    @Override
    public final void x() {
        K();
    }

    @Override
    public final void y(TLRPC.TL_dataJSON tL_dataJSON, boolean z) {
        bm.f3(new dz9(this, (byte) 1));
    }

    @Override
    public final void z(boolean z) {
        o0a o0aVar = this.O;
        if (o0aVar != null) {
            o0aVar.k(z);
        }
    }
}
