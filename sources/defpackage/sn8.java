package defpackage;

import android.app.Activity;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
public final class sn8 extends mz0 {
    public lfc O1;
    public final b7b P1;
    public boolean Q1;
    public int R1;

    public sn8(Activity activity, stb stbVar, TL_stats.TL_statsPollStats tL_statsPollStats) {
        super(activity, null, true, false, 2, stbVar);
        o0(wtb.v0(wtb.a7, stbVar));
        this.w = true;
        this.h = false;
        this.B1 = false;
        this.A1 = pl.M(12.0f);
        this.P1 = p7b.g0(tL_statsPollStats.votes_graph, qf6.M0(2131746833, null), 2, false);
        mc9 mc9Var = this.j1;
        int i = this.s0;
        mc9Var.setPadding(i, 0, i, pl.n);
        this.j1.setClipToPadding(false);
        this.j1.setSections(true);
        r6 w = this.k1.w();
        w.a(-1, 2131231275);
        w.setTranslationX(-pl.M(5.0f));
        this.O1.O(false);
    }

    public static int T0(int i, long j, int i2, y0 y0Var) {
        TL_stats.TL_statsGetPollStats tL_statsGetPollStats = new TL_stats.TL_statsGetPollStats();
        tL_statsGetPollStats.peer = ah7.s1(i).j1(j);
        tL_statsGetPollStats.msg_id = i2;
        return ConnectionsManager.getInstance(i).sendRequestTyped(tL_statsGetPollStats, new qc((byte) 0), new rn8(y0Var, (byte) 0));
    }

    @Override
    public final lc9 B0(mc9 mc9Var) {
        lfc lfcVar = new lfc(mc9Var, getContext(), this.a, 0, true, new ax4(this, (byte) 29), this.H0);
        this.O1 = lfcVar;
        lfcVar.r = false;
        return lfcVar;
    }

    @Override
    public final CharSequence E0() {
        return qf6.M0(2131746834, null);
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int v0 = wtb.v0(wtb.a7, this.H0);
            if (this.Q1 && v0 == this.R1) {
                return;
            }
            this.Q1 = true;
            this.R1 = v0;
            o0(v0);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
