package defpackage;

import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
public final class ts0 extends sz0 {
    public final int R1;
    public final String S1;
    public kgf T1;

    public ts0(e eVar, String str, af2 af2Var) {
        super(eVar, true, false, eVar.getResourceProvider());
        new FrameLayout(getContext());
        new ImageView(getContext());
        this.R1 = eVar.getCurrentAccount();
        this.S1 = str;
        S0();
        this.t1 = 0.6f;
        this.w1 = true;
        this.x1 = true;
        D();
        P0();
        rb9 rb9Var = this.m1;
        int i = this.v0;
        rb9Var.setPadding(i, 0, i, 0);
        this.m1.setOnItemClickListener(new k0(this, af2Var, (byte) 3));
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        kgf kgfVar = new kgf(rb9Var, getContext(), this.R1, 0, false, new dr0(this, (byte) 1), this.K0);
        this.T1 = kgfVar;
        kgfVar.r = false;
        return kgfVar;
    }

    @Override
    public final CharSequence E0() {
        return this.S1;
    }
}
