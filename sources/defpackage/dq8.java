package defpackage;

import android.app.Activity;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
public final class dq8 extends wz0 {
    public rhc O1;
    public final o9b P1;
    public boolean Q1;
    public int R1;

    public dq8(Activity activity, ewb ewbVar, TL_stats.TL_statsPollStats tL_statsPollStats) {
        super(activity, null, true, false, 2, ewbVar);
        o0(jwb.w0(jwb.a7, ewbVar));
        this.w = true;
        this.h = false;
        this.B1 = false;
        this.A1 = am.M(12.0f);
        this.P1 = cab.h0(tL_statsPollStats.votes_graph, jh6.M0(2131746777, null), 2, false);
        ye9 ye9Var = this.j1;
        int i = this.s0;
        ye9Var.setPadding(i, 0, i, am.n);
        this.j1.setClipToPadding(false);
        this.j1.setSections(true);
        s6 x = this.k1.x();
        x.a(-1, 2131231275);
        x.setTranslationX(-am.M(5.0f));
        this.O1.O(false);
    }

    public static int T0(int i, long j, int i2, y0 y0Var) {
        TL_stats.TL_statsGetPollStats tL_statsGetPollStats = new TL_stats.TL_statsGetPollStats();
        tL_statsGetPollStats.peer = li7.s1(i).j1(j);
        tL_statsGetPollStats.msg_id = i2;
        return ConnectionsManager.getInstance(i).sendRequestTyped(tL_statsGetPollStats, new sc((byte) 0), new cq8(y0Var, (byte) 1));
    }

    @Override
    public final xe9 B0(ye9 ye9Var) {
        rhc rhcVar = new rhc(ye9Var, getContext(), this.a, 0, true, new cq8(this, (byte) 0), this.H0);
        this.O1 = rhcVar;
        rhcVar.r = false;
        return rhcVar;
    }

    @Override
    public final CharSequence E0() {
        return jh6.M0(2131746778, null);
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int w0 = jwb.w0(jwb.a7, this.H0);
            if (this.Q1 && w0 == this.R1) {
                return;
            }
            this.Q1 = true;
            this.R1 = w0;
            o0(w0);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
