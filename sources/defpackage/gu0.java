package defpackage;

import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
public final class gu0 extends k11 {
    public final int R1;
    public final String S1;
    public suc T1;

    public gu0(e eVar, String str, hj2 hj2Var) {
        super(eVar, true, false, eVar.getResourceProvider());
        new FrameLayout(getContext());
        new ImageView(getContext());
        this.R1 = eVar.getCurrentAccount();
        this.S1 = str;
        S0();
        this.t1 = 0.6f;
        this.w1 = true;
        this.x1 = true;
        E();
        P0();
        uo9 uo9Var = this.m1;
        int i = this.v0;
        uo9Var.setPadding(i, 0, i, 0);
        this.m1.setOnItemClickListener(new k0(this, hj2Var, (byte) 3));
    }

    @Override
    public final to9 C0(uo9 uo9Var) {
        suc sucVar = new suc(uo9Var, getContext(), this.R1, 0, false, new os0(this, (byte) 1), this.K0);
        this.T1 = sucVar;
        sucVar.r = false;
        return sucVar;
    }

    @Override
    public final CharSequence F0() {
        return this.S1;
    }
}
