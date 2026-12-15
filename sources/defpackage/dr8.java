package defpackage;

import android.app.Activity;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
public final class dr8 extends wz0 {
    public kjc O1;
    public final bbb P1;
    public boolean Q1;
    public int R1;

    public dr8(Activity activity, rxb rxbVar, TL_stats.TL_statsPollStats tL_statsPollStats) {
        super(activity, null, true, false, 2, rxbVar);
        o0(vxb.u0(vxb.U6, rxbVar));
        this.w = true;
        this.h = false;
        this.B1 = false;
        this.A1 = bm.M(12.0f);
        this.P1 = pbb.h0(tL_statsPollStats.votes_graph, fi6.M0(2131746761, null), 2, false);
        ag9 ag9Var = this.j1;
        int i = this.s0;
        ag9Var.setPadding(i, 0, i, bm.n);
        this.j1.setClipToPadding(false);
        this.j1.setSections(true);
        s6 x = this.k1.x();
        x.a(-1, 2131231275);
        x.setTranslationX(-bm.M(5.0f));
        this.O1.O(false);
    }

    public static int T0(int i, long j, int i2, y0 y0Var) {
        TL_stats.TL_statsGetPollStats tL_statsGetPollStats = new TL_stats.TL_statsGetPollStats();
        tL_statsGetPollStats.peer = ij7.s1(i).j1(j);
        tL_statsGetPollStats.msg_id = i2;
        return ConnectionsManager.getInstance(i).sendRequestTyped(tL_statsGetPollStats, new tc((byte) 0), new cr8(y0Var, (byte) 1));
    }

    @Override
    public final zf9 B0(ag9 ag9Var) {
        kjc kjcVar = new kjc(ag9Var, getContext(), this.a, 0, true, new cr8(this, (byte) 0), this.H0);
        this.O1 = kjcVar;
        kjcVar.r = false;
        return kjcVar;
    }

    @Override
    public final CharSequence E0() {
        return fi6.M0(2131746762, null);
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int u0 = vxb.u0(vxb.U6, this.H0);
            if (this.Q1 && u0 == this.R1) {
                return;
            }
            this.Q1 = true;
            this.R1 = u0;
            o0(u0);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
