package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class r0b extends d01 {
    public sn3 R1;

    public r0b(Context context) {
        super(context, (e) null, true, false, (ule) null);
        D();
        this.x1 = true;
        this.w1 = true;
        P0();
        ch9 ch9Var = this.m1;
        int i = this.v0;
        ch9Var.setPadding(i, 0, i, 0);
        this.m1.l(new aua(this, (byte) 1));
        this.m1.setOnItemClickListener(new c99(this, (byte) 12));
    }

    @Override
    public final bh9 C0(ch9 ch9Var) {
        sn3 sn3Var = new sn3(ch9Var, getContext(), this.a, 0, true, this.K0);
        this.R1 = sn3Var;
        sn3Var.r = false;
        return sn3Var;
    }

    @Override
    public final CharSequence F0() {
        return fj6.M0(2131745350, null);
    }
}
