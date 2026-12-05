package defpackage;

import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
public final class hs0 extends mz0 {
    public final int O1;
    public final String P1;
    public ahc Q1;

    public hs0(e eVar, String str, jg2 jg2Var) {
        super(eVar, true, false, eVar.getResourceProvider());
        new FrameLayout(getContext());
        new ImageView(getContext());
        this.O1 = eVar.getCurrentAccount();
        this.P1 = str;
        R0();
        this.q1 = 0.6f;
        this.t1 = true;
        this.u1 = true;
        F();
        O0();
        td9 td9Var = this.j1;
        int i = this.s0;
        td9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new l0(this, jg2Var, (byte) 3));
    }

    @Override
    public final sd9 B0(td9 td9Var) {
        ahc ahcVar = new ahc(td9Var, getContext(), this.O1, 0, false, new nq0(this, (byte) 1), this.H0);
        this.Q1 = ahcVar;
        ahcVar.r = false;
        return ahcVar;
    }

    @Override
    public final CharSequence E0() {
        return this.P1;
    }
}
