package defpackage;

import android.app.Activity;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
public final class rn8 extends lz0 {
    public kfc O1;
    public final a7b P1;
    public boolean Q1;
    public int R1;

    public rn8(Activity activity, rtb rtbVar, TL_stats.TL_statsPollStats tL_statsPollStats) {
        super(activity, null, true, false, 2, rtbVar);
        o0(wtb.v0(wtb.a7, rtbVar));
        this.w = true;
        this.h = false;
        this.B1 = false;
        this.A1 = ol.M(12.0f);
        this.P1 = o7b.g0(tL_statsPollStats.votes_graph, of6.M0(2131746833, null), 2, false);
        lc9 lc9Var = this.j1;
        int i = this.s0;
        lc9Var.setPadding(i, 0, i, ol.n);
        this.j1.setClipToPadding(false);
        this.j1.setSections(true);
        r6 w = this.k1.w();
        w.a(-1, 2131231275);
        w.setTranslationX(-ol.M(5.0f));
        this.O1.O(false);
    }

    public static int T0(int i, long j, int i2, y0 y0Var) {
        TL_stats.TL_statsGetPollStats tL_statsGetPollStats = new TL_stats.TL_statsGetPollStats();
        tL_statsGetPollStats.peer = yg7.s1(i).j1(j);
        tL_statsGetPollStats.msg_id = i2;
        return ConnectionsManager.getInstance(i).sendRequestTyped(tL_statsGetPollStats, new pc((byte) 0), new qn8(y0Var, (byte) 0));
    }

    @Override
    public final kc9 B0(lc9 lc9Var) {
        kfc kfcVar = new kfc(lc9Var, getContext(), this.a, 0, true, new yw4(this, (byte) 29), this.H0);
        this.O1 = kfcVar;
        kfcVar.r = false;
        return kfcVar;
    }

    @Override
    public final CharSequence E0() {
        return of6.M0(2131746834, null);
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
            ue4.g(e, true);
        }
    }
}
