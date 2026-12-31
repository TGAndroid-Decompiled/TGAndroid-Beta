package defpackage;

import android.app.Activity;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class vn8 extends sz0 {
    public kgf R1;
    public final g4b S1;
    public boolean T1;
    public int U1;

    public vn8(Activity activity, wue wueVar, tsd tsdVar) {
        super(activity, null, true, false, 2, wueVar);
        o0(ave.u0(ave.U6, wueVar));
        this.w = true;
        this.h = false;
        this.E1 = false;
        this.D1 = pm.M(12.0f);
        this.S1 = t4b.n0(tsdVar.votes_graph, rf6.M0(2131746650, null), 2, false);
        rb9 rb9Var = this.m1;
        int i = this.v0;
        rb9Var.setPadding(i, 0, i, pm.n);
        this.m1.setClipToPadding(false);
        this.m1.setSections(true);
        t6 y = this.n1.y();
        y.a(-1, 2131231278);
        y.setTranslationX(-pm.M(5.0f));
        this.R1.O(false);
    }

    public static int U0(int i, long j, int i2, x0 x0Var) {
        ?? tLMethod = new TLMethod();
        tLMethod.peer = gg7.w1(i).n1(j);
        tLMethod.msg_id = i2;
        return ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new mc((byte) 0), new un8(x0Var, (byte) 1));
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        kgf kgfVar = new kgf(rb9Var, getContext(), this.a, 0, true, new un8(this, (byte) 0), this.K0);
        this.R1 = kgfVar;
        kgfVar.r = false;
        return kgfVar;
    }

    @Override
    public final CharSequence E0() {
        return rf6.M0(2131746651, null);
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int u0 = ave.u0(ave.U6, this.K0);
            if (this.T1 && u0 == this.U1) {
                return;
            }
            this.T1 = true;
            this.U1 = u0;
            o0(u0);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
