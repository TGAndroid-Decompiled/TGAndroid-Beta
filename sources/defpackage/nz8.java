package defpackage;

import android.app.Activity;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tlgen.TLMethod_stats_getPollStats;
public final class nz8 extends k11 {
    public suc R1;
    public final ykb S1;
    public boolean T1;
    public int U1;

    public nz8(Activity activity, h8c h8cVar, TL_stats.TL_statsPollStats tL_statsPollStats) {
        super(activity, null, true, false, 2, h8cVar);
        o0(l8c.u0(l8c.U6, h8cVar));
        this.w = true;
        this.h = false;
        this.E1 = false;
        this.D1 = cn.M(12.0f);
        this.S1 = llb.n0(tL_statsPollStats.votes_graph, xo6.M0(2131746680, null), 2, false);
        uo9 uo9Var = this.m1;
        int i = this.v0;
        uo9Var.setPadding(i, 0, i, cn.n);
        this.m1.setClipToPadding(false);
        this.m1.setSections(true);
        s6 y = this.n1.y();
        y.a(-1, 2131231278);
        y.setTranslationX(-cn.M(5.0f));
        this.R1.O(false);
    }

    public static int U0(int i, long j, int i2, x0 x0Var) {
        TLMethod_stats_getPollStats tLMethod_stats_getPollStats = new TLMethod_stats_getPollStats();
        tLMethod_stats_getPollStats.peer = pq7.v1(i).m1(j);
        tLMethod_stats_getPollStats.msg_id = i2;
        return ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod_stats_getPollStats, new oc((byte) 0), new mz8(x0Var, (byte) 1));
    }

    @Override
    public final to9 C0(uo9 uo9Var) {
        suc sucVar = new suc(uo9Var, getContext(), this.a, 0, true, new mz8(this, (byte) 0), this.K0);
        this.R1 = sucVar;
        sucVar.r = false;
        return sucVar;
    }

    @Override
    public final CharSequence F0() {
        return xo6.M0(2131746681, null);
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int u0 = l8c.u0(l8c.U6, this.K0);
            if (this.T1 && u0 == this.U1) {
                return;
            }
            this.T1 = true;
            this.U1 = u0;
            o0(u0);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
