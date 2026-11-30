package defpackage;

import android.app.Activity;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
public final class nk8 extends oy0 {
    public ccc S1;
    public final w3b T1;
    public boolean U1;
    public int V1;

    public nk8(Activity activity, kqb kqbVar, TL_stats.TL_statsPollStats tL_statsPollStats) {
        super(activity, null, true, false, 2, kqbVar);
        s0(pqb.v0(pqb.a7, kqbVar));
        this.x = true;
        this.n = false;
        this.F1 = false;
        this.E1 = gl.M(12.0f);
        this.T1 = k4b.e0(tL_statsPollStats.votes_graph, sc6.M0(2131746838, null), 2, false);
        l99 l99Var = this.n1;
        int i = this.u0;
        l99Var.setPadding(i, 0, i, gl.n);
        this.n1.setClipToPadding(false);
        this.n1.setSections(true);
        r6 u = this.o1.u();
        u.a(-1, 2131231275);
        u.setTranslationX(-gl.M(5.0f));
        this.S1.O(false);
    }

    public static int Z0(int i, long j, int i2, y0 y0Var) {
        TL_stats.TL_statsGetPollStats tL_statsGetPollStats = new TL_stats.TL_statsGetPollStats();
        tL_statsGetPollStats.peer = ce7.s1(i).j1(j);
        tL_statsGetPollStats.msg_id = i2;
        return ConnectionsManager.getInstance(i).sendRequestTyped(tL_statsGetPollStats, new hc((byte) 0), new vu4(y0Var, (byte) 29));
    }

    @Override
    public final k99 H0(l99 l99Var) {
        ccc cccVar = new ccc(l99Var, getContext(), this.a, 0, true, new vu4(this, (byte) 28), this.J0);
        this.S1 = cccVar;
        cccVar.r = false;
        return cccVar;
    }

    @Override
    public final CharSequence K0() {
        return sc6.M0(2131746839, null);
    }

    @Override
    public final void p0() {
        super.p0();
        try {
            int v0 = pqb.v0(pqb.a7, this.J0);
            if (this.U1 && v0 == this.V1) {
                return;
            }
            this.U1 = true;
            this.V1 = v0;
            s0(v0);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
