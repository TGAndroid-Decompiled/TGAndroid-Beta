package defpackage;

import android.app.Activity;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
public final class ay8 extends k01 {
    public ksc R1;
    public final ajb S1;
    public boolean T1;
    public int U1;

    public ay8(Activity activity, f6c f6cVar, TL_stats.TL_statsPollStats tL_statsPollStats) {
        super(activity, null, true, false, 2, f6cVar);
        n0(j6c.u0(j6c.U6, f6cVar));
        this.w = true;
        this.h = false;
        this.E1 = false;
        this.D1 = cm.M(12.0f);
        this.S1 = njb.n0(tL_statsPollStats.votes_graph, on6.M0(2131746725, null), 2, false);
        bn9 bn9Var = this.m1;
        int i = this.v0;
        bn9Var.setPadding(i, 0, i, cm.n);
        this.m1.setClipToPadding(false);
        this.m1.setSections(true);
        s6 w = this.n1.w();
        w.a(-1, 2131231277);
        w.setTranslationX(-cm.M(5.0f));
        this.R1.O(false);
    }

    public static int T0(int i, long j, int i2, x0 x0Var) {
        TL_stats.TL_statsGetPollStats tL_statsGetPollStats = new TL_stats.TL_statsGetPollStats();
        tL_statsGetPollStats.peer = ep7.s1(i).j1(j);
        tL_statsGetPollStats.msg_id = i2;
        return ConnectionsManager.getInstance(i).sendRequestTyped(tL_statsGetPollStats, new tc((byte) 0), new zx8(x0Var, (byte) 1));
    }

    @Override
    public final an9 B0(bn9 bn9Var) {
        ksc kscVar = new ksc(bn9Var, getContext(), this.a, 0, true, new zx8(this, (byte) 0), this.K0);
        this.R1 = kscVar;
        kscVar.r = false;
        return kscVar;
    }

    @Override
    public final CharSequence E0() {
        return on6.M0(2131746726, null);
    }

    @Override
    public final void k0() {
        super.k0();
        try {
            int u0 = j6c.u0(j6c.U6, this.K0);
            if (this.T1 && u0 == this.U1) {
                return;
            }
            this.T1 = true;
            this.U1 = u0;
            n0(u0);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
