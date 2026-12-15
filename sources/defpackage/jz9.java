package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class jz9 extends qg6 {
    public static final ArrayList Z = new ArrayList();
    public static final ArrayList a0 = new ArrayList();
    public p0a O;
    public boolean P;
    public ez9 Q;
    public long R;
    public long S;
    public long T;
    public o0a U;
    public iz9 V;
    public volatile int W;
    public volatile int X;
    public sg6 Y;

    public static void I(o0a o0aVar, Runnable runnable) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = Z;
            if (i >= arrayList3.size()) {
                break;
            }
            jz9 jz9Var = (jz9) arrayList3.get(i);
            if (jz9Var.U == o0aVar) {
                jz9Var.V = new iz9(jz9Var, o0aVar);
            }
            p0a p0aVar = jz9Var.O;
            if (p0aVar != null) {
                arrayList.add(p0aVar);
                arrayList2.add(jz9Var.V);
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
        fz9 fz9Var = new fz9(new int[]{size}, runnable, (byte) 0);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((p0a) arrayList.get(i2)).l((o0a) arrayList2.get(i2), fz9Var);
        }
        for (int i3 = 0; i3 < arrayList4.size(); i3++) {
            p0a p0aVar2 = (p0a) arrayList4.get(i3);
            p0aVar2.getClass();
            if (!p0aVar2.b.post(new i0a(p0aVar2, fz9Var, (byte) 1))) {
                fz9Var.run();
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
                    cg4.b("[LivePlayer] rejoin in " + elapsedRealtime + " ms");
                    ez9 ez9Var = new ez9(this, (byte) 0);
                    this.Q = ez9Var;
                    bm.g3(ez9Var, elapsedRealtime);
                    return;
                }
                J();
            }
        }
    }

    public final void L(o0a o0aVar) {
        iz9 iz9Var;
        if (this.U != o0aVar) {
            this.U = o0aVar;
            if (o0aVar != null) {
                iz9Var = new iz9(this, o0aVar);
            } else {
                iz9Var = null;
            }
            this.V = iz9Var;
            p0a p0aVar = this.O;
            if (p0aVar != null) {
                p0aVar.l(iz9Var, null);
            }
        }
    }

    @Override
    public final void a() {
        p0a p0aVar = this.O;
        if (p0aVar != null) {
            p0aVar.b.post(new gu(p0aVar, this.H, (byte) 5));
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
        ez9 ez9Var = this.Q;
        if (ez9Var != null) {
            bm.r(ez9Var);
            this.Q = null;
        }
        this.P = false;
        p0a p0aVar = this.O;
        if (p0aVar != null) {
            this.O = null;
            this.V = null;
            a0.add(p0aVar);
            gz9 gz9Var = new gz9(p0aVar, (byte) 0);
            if (!p0aVar.b.post(new i0a(p0aVar, gz9Var, (byte) 1))) {
                gz9Var.run();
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
        bm.f3(new uy9(this, tL_error, (byte) 3));
    }

    @Override
    public final void x() {
        K();
    }

    @Override
    public final void y(TLRPC.TL_dataJSON tL_dataJSON, boolean z) {
        bm.f3(new ez9(this, (byte) 1));
    }

    @Override
    public final void z(boolean z) {
        p0a p0aVar = this.O;
        if (p0aVar != null) {
            p0aVar.k(z);
        }
    }
}
