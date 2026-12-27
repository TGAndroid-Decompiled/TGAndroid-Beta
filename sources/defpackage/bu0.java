package defpackage;

import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
public final class bu0 extends e11 {
    public final int R1;
    public final String S1;
    public wde T1;

    public bu0(e eVar, String str, yi2 yi2Var) {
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
        oo9 oo9Var = this.m1;
        int i = this.v0;
        oo9Var.setPadding(i, 0, i, 0);
        this.m1.setOnItemClickListener(new k0(this, yi2Var, (byte) 3));
    }

    @Override
    public final no9 C0(oo9 oo9Var) {
        wde wdeVar = new wde(oo9Var, getContext(), this.R1, 0, false, new js0(this, (byte) 1), this.K0);
        this.T1 = wdeVar;
        wdeVar.r = false;
        return wdeVar;
    }

    @Override
    public final CharSequence F0() {
        return this.S1;
    }
}
