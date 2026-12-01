package defpackage;

import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
public final class ur0 extends zy0 {
    public final int O1;
    public final String P1;
    public qec Q1;

    public ur0(e eVar, String str, wf2 wf2Var) {
        super(eVar, true, false, eVar.getResourceProvider());
        new FrameLayout(getContext());
        new ImageView(getContext());
        this.O1 = eVar.getCurrentAccount();
        this.P1 = str;
        R0();
        this.q1 = 0.6f;
        this.t1 = true;
        this.u1 = true;
        G();
        O0();
        ub9 ub9Var = this.j1;
        int i = this.s0;
        ub9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new l0(this, wf2Var, (byte) 3));
    }

    @Override
    public final tb9 B0(ub9 ub9Var) {
        qec qecVar = new qec(ub9Var, getContext(), this.O1, 0, false, new aq0(this, (byte) 1), this.H0);
        this.Q1 = qecVar;
        qecVar.r = false;
        return qecVar;
    }

    @Override
    public final CharSequence E0() {
        return this.P1;
    }
}
