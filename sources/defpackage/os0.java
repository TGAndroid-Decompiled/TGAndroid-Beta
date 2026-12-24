package defpackage;

import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
public final class os0 extends sz0 {
    public final int O1;
    public final String P1;
    public jmc Q1;

    public os0(e eVar, String str, ah2 ah2Var) {
        super(eVar, true, false, eVar.getResourceProvider());
        new FrameLayout(getContext());
        new ImageView(getContext());
        this.O1 = eVar.getCurrentAccount();
        this.P1 = str;
        S0();
        this.q1 = 0.6f;
        this.t1 = true;
        this.u1 = true;
        F();
        P0();
        bi9 bi9Var = this.j1;
        int i = this.s0;
        bi9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new l0(this, ah2Var, (byte) 3));
    }

    @Override
    public final ai9 C0(bi9 bi9Var) {
        jmc jmcVar = new jmc(bi9Var, getContext(), this.O1, 0, false, new wq0(this, (byte) 1), this.H0);
        this.Q1 = jmcVar;
        jmcVar.r = false;
        return jmcVar;
    }

    @Override
    public final CharSequence F0() {
        return this.P1;
    }
}
