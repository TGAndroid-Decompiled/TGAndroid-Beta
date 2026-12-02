package defpackage;

import android.app.Activity;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
public final class dn8 extends zy0 {
    public qec O1;
    public final i6b P1;
    public boolean Q1;
    public int R1;

    public dn8(Activity activity, atb atbVar, TL_stats.TL_statsPollStats tL_statsPollStats) {
        super(activity, null, true, false, 2, atbVar);
        o0(etb.v0(etb.a7, atbVar));
        this.w = true;
        this.h = false;
        this.B1 = false;
        this.A1 = gl.M(12.0f);
        this.P1 = w6b.g0(tL_statsPollStats.votes_graph, ue6.M0(2131746833, null), 2, false);
        ub9 ub9Var = this.j1;
        int i = this.s0;
        ub9Var.setPadding(i, 0, i, gl.n);
        this.j1.setClipToPadding(false);
        this.j1.setSections(true);
        r6 x = this.k1.x();
        x.a(-1, 2131231275);
        x.setTranslationX(-gl.M(5.0f));
        this.O1.O(false);
    }

    public static int T0(int i, long j, int i2, y0 y0Var) {
        TL_stats.TL_statsGetPollStats tL_statsGetPollStats = new TL_stats.TL_statsGetPollStats();
        tL_statsGetPollStats.peer = fg7.s1(i).j1(j);
        tL_statsGetPollStats.msg_id = i2;
        return ConnectionsManager.getInstance(i).sendRequestTyped(tL_statsGetPollStats, new hc((byte) 0), new cn8(y0Var, (byte) 0));
    }

    @Override
    public final tb9 B0(ub9 ub9Var) {
        qec qecVar = new qec(ub9Var, getContext(), this.a, 0, true, new ew4(this, (byte) 29), this.H0);
        this.O1 = qecVar;
        qecVar.r = false;
        return qecVar;
    }

    @Override
    public final CharSequence E0() {
        return ue6.M0(2131746834, null);
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int v0 = etb.v0(etb.a7, this.H0);
            if (this.Q1 && v0 == this.R1) {
                return;
            }
            this.Q1 = true;
            this.R1 = v0;
            o0(v0);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
