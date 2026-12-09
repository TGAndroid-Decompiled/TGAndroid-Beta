package defpackage;

import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
public final class rs0 extends wz0 {
    public final int O1;
    public final String P1;
    public bic Q1;

    public rs0(e eVar, String str, sg2 sg2Var) {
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
        hf9 hf9Var = this.j1;
        int i = this.s0;
        hf9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new l0(this, sg2Var, (byte) 3));
    }

    @Override
    public final gf9 B0(hf9 hf9Var) {
        bic bicVar = new bic(hf9Var, getContext(), this.O1, 0, false, new xq0(this, (byte) 1), this.H0);
        this.Q1 = bicVar;
        bicVar.r = false;
        return bicVar;
    }

    @Override
    public final CharSequence E0() {
        return this.P1;
    }
}
