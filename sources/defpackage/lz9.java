package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class lz9 extends sg6 {
    public static final ArrayList Z = new ArrayList();
    public static final ArrayList a0 = new ArrayList();
    public r0a O;
    public boolean P;
    public gz9 Q;
    public long R;
    public long S;
    public long T;
    public q0a U;
    public kz9 V;
    public volatile int W;
    public volatile int X;
    public ug6 Y;

    public static void I(q0a q0aVar, Runnable runnable) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = Z;
            if (i >= arrayList3.size()) {
                break;
            }
            lz9 lz9Var = (lz9) arrayList3.get(i);
            if (lz9Var.U == q0aVar) {
                lz9Var.V = new kz9(lz9Var, q0aVar);
            }
            r0a r0aVar = lz9Var.O;
            if (r0aVar != null) {
                arrayList.add(r0aVar);
                arrayList2.add(lz9Var.V);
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
        hz9 hz9Var = new hz9(new int[]{size}, runnable, (byte) 0);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((r0a) arrayList.get(i2)).l((q0a) arrayList2.get(i2), hz9Var);
        }
        for (int i3 = 0; i3 < arrayList4.size(); i3++) {
            r0a r0aVar2 = (r0a) arrayList4.get(i3);
            r0aVar2.getClass();
            if (!r0aVar2.b.post(new k0a(r0aVar2, hz9Var, (byte) 1))) {
                hz9Var.run();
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
                    gz9 gz9Var = new gz9(this, (byte) 0);
                    this.Q = gz9Var;
                    bm.g3(gz9Var, elapsedRealtime);
                    return;
                }
                J();
            }
        }
    }

    public final void L(q0a q0aVar) {
        kz9 kz9Var;
        if (this.U != q0aVar) {
            this.U = q0aVar;
            if (q0aVar != null) {
                kz9Var = new kz9(this, q0aVar);
            } else {
                kz9Var = null;
            }
            this.V = kz9Var;
            r0a r0aVar = this.O;
            if (r0aVar != null) {
                r0aVar.l(kz9Var, null);
            }
        }
    }

    @Override
    public final void a() {
        r0a r0aVar = this.O;
        if (r0aVar != null) {
            r0aVar.b.post(new gu(r0aVar, this.H, (byte) 5));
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
        gz9 gz9Var = this.Q;
        if (gz9Var != null) {
            bm.r(gz9Var);
            this.Q = null;
        }
        this.P = false;
        r0a r0aVar = this.O;
        if (r0aVar != null) {
            this.O = null;
            this.V = null;
            a0.add(r0aVar);
            iz9 iz9Var = new iz9(r0aVar, (byte) 0);
            if (!r0aVar.b.post(new k0a(r0aVar, iz9Var, (byte) 1))) {
                iz9Var.run();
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
        bm.f3(new wy9(this, tL_error, (byte) 3));
    }

    @Override
    public final void x() {
        K();
    }

    @Override
    public final void y(TLRPC.TL_dataJSON tL_dataJSON, boolean z) {
        bm.f3(new gz9(this, (byte) 1));
    }

    @Override
    public final void z(boolean z) {
        r0a r0aVar = this.O;
        if (r0aVar != null) {
            r0aVar.k(z);
        }
    }
}
