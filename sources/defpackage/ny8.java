package defpackage;

import android.app.Activity;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tlgen.TLMethod_stats_getPollStats;
public final class ny8 extends j11 {
    public jtc R1;
    public final zjb S1;
    public boolean T1;
    public int U1;

    public ny8(Activity activity, z6c z6cVar, TL_stats.TL_statsPollStats tL_statsPollStats) {
        super(activity, null, true, false, 2, z6cVar);
        o0(d7c.u0(d7c.U6, z6cVar));
        this.w = true;
        this.h = false;
        this.E1 = false;
        this.D1 = cn.M(12.0f);
        this.S1 = mkb.n0(tL_statsPollStats.votes_graph, uo6.M0(2131746683, null), 2, false);
        un9 un9Var = this.m1;
        int i = this.v0;
        un9Var.setPadding(i, 0, i, cn.n);
        this.m1.setClipToPadding(false);
        this.m1.setSections(true);
        s6 z = this.n1.z();
        z.a(-1, 2131231278);
        z.setTranslationX(-cn.M(5.0f));
        this.R1.O(false);
    }

    public static int U0(int i, long j, int i2, x0 x0Var) {
        TLMethod_stats_getPollStats tLMethod_stats_getPollStats = new TLMethod_stats_getPollStats();
        tLMethod_stats_getPollStats.peer = cq7.w1(i).n1(j);
        tLMethod_stats_getPollStats.msg_id = i2;
        return ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod_stats_getPollStats, new oc((byte) 0), new my8(x0Var, (byte) 1));
    }

    @Override
    public final tn9 C0(un9 un9Var) {
        jtc jtcVar = new jtc(un9Var, getContext(), this.a, 0, true, new my8(this, (byte) 0), this.K0);
        this.R1 = jtcVar;
        jtcVar.r = false;
        return jtcVar;
    }

    @Override
    public final CharSequence F0() {
        return uo6.M0(2131746684, null);
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int u0 = d7c.u0(d7c.U6, this.K0);
            if (this.T1 && u0 == this.U1) {
                return;
            }
            this.T1 = true;
            this.U1 = u0;
            o0(u0);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
