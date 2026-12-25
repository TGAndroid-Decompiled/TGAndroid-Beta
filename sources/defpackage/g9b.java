package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class g9b extends j11 {
    public wq3 R1;

    public g9b(Context context) {
        super(context, (e) null, true, false, (z6c) null);
        E();
        this.x1 = true;
        this.w1 = true;
        P0();
        un9 un9Var = this.m1;
        int i = this.v0;
        un9Var.setPadding(i, 0, i, 0);
        this.m1.l(new wj7(this, (byte) 28));
        this.m1.setOnItemClickListener(new nf9(this, (byte) 12));
    }

    @Override
    public final tn9 C0(un9 un9Var) {
        wq3 wq3Var = new wq3(un9Var, getContext(), this.a, 0, true, this.K0);
        this.R1 = wq3Var;
        wq3Var.r = false;
        return wq3Var;
    }

    @Override
    public final CharSequence F0() {
        return uo6.M0(2131745383, null);
    }
}
