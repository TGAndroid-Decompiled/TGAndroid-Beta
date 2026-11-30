package defpackage;

import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
public final class jr0 extends oy0 {
    public final int S1;
    public final String T1;
    public jdc U1;

    public jr0(e eVar, String str, df2 df2Var) {
        super(eVar, true, false, eVar.getResourceProvider());
        new FrameLayout(getContext());
        new ImageView(getContext());
        this.S1 = eVar.getCurrentAccount();
        this.T1 = str;
        X0();
        this.u1 = 0.6f;
        this.x1 = true;
        this.y1 = true;
        J();
        U0();
        ra9 ra9Var = this.n1;
        int i = this.u0;
        ra9Var.setPadding(i, 0, i, 0);
        this.n1.setOnItemClickListener(new l0(this, df2Var, (byte) 3));
    }

    @Override
    public final qa9 H0(ra9 ra9Var) {
        jdc jdcVar = new jdc(ra9Var, getContext(), this.S1, 0, false, new pp0(this, (byte) 1), this.J0);
        this.U1 = jdcVar;
        jdcVar.r = false;
        return jdcVar;
    }

    @Override
    public final CharSequence K0() {
        return this.T1;
    }
}
