package defpackage;

import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
public final class hs0 extends mz0 {
    public final int O1;
    public final String P1;
    public lfc Q1;

    public hs0(e eVar, String str, kg2 kg2Var) {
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
        mc9 mc9Var = this.j1;
        int i = this.s0;
        mc9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new l0(this, kg2Var, (byte) 3));
    }

    @Override
    public final lc9 B0(mc9 mc9Var) {
        lfc lfcVar = new lfc(mc9Var, getContext(), this.O1, 0, false, new nq0(this, (byte) 1), this.H0);
        this.Q1 = lfcVar;
        lfcVar.r = false;
        return lfcVar;
    }

    @Override
    public final CharSequence E0() {
        return this.P1;
    }
}
