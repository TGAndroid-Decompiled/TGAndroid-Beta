package defpackage;

import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
public final class ss0 extends wz0 {
    public final int O1;
    public final String P1;
    public vjc Q1;

    public ss0(e eVar, String str, ah2 ah2Var) {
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
        gg9 gg9Var = this.j1;
        int i = this.s0;
        gg9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new l0(this, ah2Var, (byte) 3));
    }

    @Override
    public final fg9 B0(gg9 gg9Var) {
        vjc vjcVar = new vjc(gg9Var, getContext(), this.O1, 0, false, new yq0(this, (byte) 1), this.H0);
        this.Q1 = vjcVar;
        vjcVar.r = false;
        return vjcVar;
    }

    @Override
    public final CharSequence E0() {
        return this.P1;
    }
}
