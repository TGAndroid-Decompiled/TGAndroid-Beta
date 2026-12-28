package defpackage;

import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
public final class et0 extends d01 {
    public final int R1;
    public final String S1;
    public o4f T1;

    public et0(e eVar, String str, mg2 mg2Var) {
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
        kf9 kf9Var = this.m1;
        int i = this.v0;
        kf9Var.setPadding(i, 0, i, 0);
        this.m1.setOnItemClickListener(new k0(this, mg2Var, (byte) 3));
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        o4f o4fVar = new o4f(kf9Var, getContext(), this.R1, 0, false, new lr0(this, (byte) 1), this.K0);
        this.T1 = o4fVar;
        o4fVar.r = false;
        return o4fVar;
    }

    @Override
    public final CharSequence F0() {
        return this.S1;
    }
}
