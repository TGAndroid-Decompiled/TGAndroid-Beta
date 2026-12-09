package defpackage;

import android.app.Activity;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
public final class nq8 extends wz0 {
    public bic O1;
    public final t9b P1;
    public boolean Q1;
    public int R1;

    public nq8(Activity activity, iwb iwbVar, TL_stats.TL_statsPollStats tL_statsPollStats) {
        super(activity, null, true, false, 2, iwbVar);
        o0(nwb.w0(nwb.a7, iwbVar));
        this.w = true;
        this.h = false;
        this.B1 = false;
        this.A1 = bm.M(12.0f);
        this.P1 = hab.g0(tL_statsPollStats.votes_graph, kh6.M0(2131746785, null), 2, false);
        hf9 hf9Var = this.j1;
        int i = this.s0;
        hf9Var.setPadding(i, 0, i, bm.n);
        this.j1.setClipToPadding(false);
        this.j1.setSections(true);
        s6 x = this.k1.x();
        x.a(-1, 2131231275);
        x.setTranslationX(-bm.M(5.0f));
        this.O1.O(false);
    }

    public static int T0(int i, long j, int i2, y0 y0Var) {
        TL_stats.TL_statsGetPollStats tL_statsGetPollStats = new TL_stats.TL_statsGetPollStats();
        tL_statsGetPollStats.peer = xi7.s1(i).j1(j);
        tL_statsGetPollStats.msg_id = i2;
        return ConnectionsManager.getInstance(i).sendRequestTyped(tL_statsGetPollStats, new tc((byte) 0), new mq8(y0Var, (byte) 1));
    }

    @Override
    public final gf9 B0(hf9 hf9Var) {
        bic bicVar = new bic(hf9Var, getContext(), this.a, 0, true, new mq8(this, (byte) 0), this.H0);
        this.O1 = bicVar;
        bicVar.r = false;
        return bicVar;
    }

    @Override
    public final CharSequence E0() {
        return kh6.M0(2131746786, null);
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int w0 = nwb.w0(nwb.a7, this.H0);
            if (this.Q1 && w0 == this.R1) {
                return;
            }
            this.Q1 = true;
            this.R1 = w0;
            o0(w0);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
