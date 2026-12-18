package defpackage;

import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
public final class gt0 extends k01 {
    public final int R1;
    public final String S1;
    public ksc T1;

    public gt0(e eVar, String str, di2 di2Var) {
        super(eVar, true, false, eVar.getResourceProvider());
        new FrameLayout(getContext());
        new ImageView(getContext());
        this.R1 = eVar.getCurrentAccount();
        this.S1 = str;
        R0();
        this.t1 = 0.6f;
        this.w1 = true;
        this.x1 = true;
        D();
        O0();
        bn9 bn9Var = this.m1;
        int i = this.v0;
        bn9Var.setPadding(i, 0, i, 0);
        this.m1.setOnItemClickListener(new k0(this, di2Var, (byte) 3));
    }

    @Override
    public final an9 B0(bn9 bn9Var) {
        ksc kscVar = new ksc(bn9Var, getContext(), this.R1, 0, false, new or0(this, (byte) 1), this.K0);
        this.T1 = kscVar;
        kscVar.r = false;
        return kscVar;
    }

    @Override
    public final CharSequence E0() {
        return this.S1;
    }
}
