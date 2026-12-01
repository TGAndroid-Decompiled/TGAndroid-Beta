package defpackage;

import android.app.Activity;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
public final class cn8 extends zy0 {
    public oec O1;
    public final h6b P1;
    public boolean Q1;
    public int R1;

    public cn8(Activity activity, ysb ysbVar, TL_stats.TL_statsPollStats tL_statsPollStats) {
        super(activity, null, true, false, 2, ysbVar);
        o0(ctb.v0(ctb.a7, ysbVar));
        this.w = true;
        this.h = false;
        this.B1 = false;
        this.A1 = gl.M(12.0f);
        this.P1 = v6b.f0(tL_statsPollStats.votes_graph, ve6.M0(2131746838, null), 2, false);
        tb9 tb9Var = this.j1;
        int i = this.s0;
        tb9Var.setPadding(i, 0, i, gl.n);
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
        return ConnectionsManager.getInstance(i).sendRequestTyped(tL_statsGetPollStats, new hc((byte) 0), new bn8(y0Var, (byte) 0));
    }

    @Override
    public final sb9 B0(tb9 tb9Var) {
        oec oecVar = new oec(tb9Var, getContext(), this.a, 0, true, new fw4(this, (byte) 29), this.H0);
        this.O1 = oecVar;
        oecVar.r = false;
        return oecVar;
    }

    @Override
    public final CharSequence E0() {
        return ve6.M0(2131746839, null);
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int v0 = ctb.v0(ctb.a7, this.H0);
            if (this.Q1 && v0 == this.R1) {
                return;
            }
            this.Q1 = true;
            this.R1 = v0;
            o0(v0);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }
}
