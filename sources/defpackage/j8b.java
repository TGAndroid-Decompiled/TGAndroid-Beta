package defpackage;

import android.content.Context;
public final class j8b extends k01 {
    public tp3 R1;

    public j8b(Context context) {
        super(context, null, true, false, null);
        D();
        this.x1 = true;
        this.w1 = true;
        O0();
        bn9 bn9Var = this.m1;
        int i = this.v0;
        bn9Var.setPadding(i, 0, i, 0);
        this.m1.l(new xu7(this, (byte) 27));
        this.m1.setOnItemClickListener(new fj9(this, (byte) 11));
    }

    @Override
    public final an9 B0(bn9 bn9Var) {
        tp3 tp3Var = new tp3(bn9Var, getContext(), this.a, 0, true, this.K0);
        this.R1 = tp3Var;
        tp3Var.r = false;
        return tp3Var;
    }

    @Override
    public final CharSequence E0() {
        return on6.M0(2131745425, null);
    }
}
