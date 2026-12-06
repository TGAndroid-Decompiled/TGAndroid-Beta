package defpackage;

import android.app.Activity;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
public final class ip8 extends rz0 {
    public hhc O1;
    public final x8b P1;
    public boolean Q1;
    public int R1;

    public ip8(Activity activity, nvb nvbVar, TL_stats.TL_statsPollStats tL_statsPollStats) {
        super(activity, null, true, false, 2, nvbVar);
        o0(svb.w0(svb.a7, nvbVar));
        this.w = true;
        this.h = false;
        this.B1 = false;
        this.A1 = ul.M(12.0f);
        this.P1 = l9b.g0(tL_statsPollStats.votes_graph, fg6.M0(2131746794, null), 2, false);
        ce9 ce9Var = this.j1;
        int i = this.s0;
        ce9Var.setPadding(i, 0, i, ul.n);
        this.j1.setClipToPadding(false);
        this.j1.setSections(true);
        s6 x = this.k1.x();
        x.a(-1, 2131231275);
        x.setTranslationX(-ul.M(5.0f));
        this.O1.O(false);
    }

    public static int T0(int i, long j, int i2, y0 y0Var) {
        TL_stats.TL_statsGetPollStats tL_statsGetPollStats = new TL_stats.TL_statsGetPollStats();
        tL_statsGetPollStats.peer = qh7.s1(i).j1(j);
        tL_statsGetPollStats.msg_id = i2;
        return ConnectionsManager.getInstance(i).sendRequestTyped(tL_statsGetPollStats, new sc((byte) 0), new hp8(y0Var, (byte) 1));
    }

    @Override
    public final be9 B0(ce9 ce9Var) {
        hhc hhcVar = new hhc(ce9Var, getContext(), this.a, 0, true, new hp8(this, (byte) 0), this.H0);
        this.O1 = hhcVar;
        hhcVar.r = false;
        return hhcVar;
    }

    @Override
    public final CharSequence E0() {
        return fg6.M0(2131746795, null);
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int w0 = svb.w0(svb.a7, this.H0);
            if (this.Q1 && w0 == this.R1) {
                return;
            }
            this.Q1 = true;
            this.R1 = w0;
            o0(w0);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
