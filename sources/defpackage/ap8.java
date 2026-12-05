package defpackage;

import android.app.Activity;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
public final class ap8 extends mz0 {
    public ahc O1;
    public final o8b P1;
    public boolean Q1;
    public int R1;

    public ap8(Activity activity, hvb hvbVar, TL_stats.TL_statsPollStats tL_statsPollStats) {
        super(activity, null, true, false, 2, hvbVar);
        o0(lvb.v0(lvb.a7, hvbVar));
        this.w = true;
        this.h = false;
        this.B1 = false;
        this.A1 = pl.M(12.0f);
        this.P1 = c9b.g0(tL_statsPollStats.votes_graph, ag6.M0(2131746793, null), 2, false);
        td9 td9Var = this.j1;
        int i = this.s0;
        td9Var.setPadding(i, 0, i, pl.n);
        this.j1.setClipToPadding(false);
        this.j1.setSections(true);
        r6 w = this.k1.w();
        w.a(-1, 2131231275);
        w.setTranslationX(-pl.M(5.0f));
        this.O1.O(false);
    }

    public static int T0(int i, long j, int i2, y0 y0Var) {
        TL_stats.TL_statsGetPollStats tL_statsGetPollStats = new TL_stats.TL_statsGetPollStats();
        tL_statsGetPollStats.peer = kh7.s1(i).j1(j);
        tL_statsGetPollStats.msg_id = i2;
        return ConnectionsManager.getInstance(i).sendRequestTyped(tL_statsGetPollStats, new qc((byte) 0), new zo8(y0Var, (byte) 1));
    }

    @Override
    public final sd9 B0(td9 td9Var) {
        ahc ahcVar = new ahc(td9Var, getContext(), this.a, 0, true, new zo8(this, (byte) 0), this.H0);
        this.O1 = ahcVar;
        ahcVar.r = false;
        return ahcVar;
    }

    @Override
    public final CharSequence E0() {
        return ag6.M0(2131746794, null);
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int v0 = lvb.v0(lvb.a7, this.H0);
            if (this.Q1 && v0 == this.R1) {
                return;
            }
            this.Q1 = true;
            this.R1 = v0;
            o0(v0);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}
