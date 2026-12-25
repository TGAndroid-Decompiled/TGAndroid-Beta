package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class jc1 extends FrameLayout implements w6c {
    public final ub9 a;
    public final mc9 b;
    public TLRPC.Chat c;

    public jc1(Context context) {
        super(context);
        int i;
        int M;
        String M0 = uo6.M0(2131742887, null);
        mc9 mc9Var = new mc9(context);
        this.b = mc9Var;
        int ceil = (int) Math.ceil(mc9Var.getPaint().measureText(M0));
        ub9 ub9Var = new ub9(context, null);
        this.a = ub9Var;
        ub9Var.Q0 = true;
        ub9Var.I0 = true;
        if (uo6.a0) {
            i = cn.M(44.0f) + ceil;
        } else {
            i = 0;
        }
        if (uo6.a0) {
            M = 0;
        } else {
            M = cn.M(44.0f) + ceil;
        }
        ub9Var.setPadding(i, 0, M, 0);
        ub9Var.e0 = 0;
        ub9Var.f0 = -cn.M(4.0f);
        addView(ub9Var, eff.c(-1.0f, -1));
        mc9Var.setText(M0);
        mc9Var.setTextSize(1, 14.0f);
        f8c.X(mc9Var, d7c.Bi, null);
        mc9Var.setProgressColor(d7c.v0(null, d7c.wi, false));
        int i2 = d7c.Ql;
        int v0 = d7c.v0(null, i2, false);
        d7c.v0(null, d7c.zi, false);
        mc9Var.setBackground(v6c.e(v0, 16.0f));
        Drawable background = mc9Var.getBackground();
        b8c M2 = f8c.M(i2);
        mc9Var.setBackground(background);
        f8c.j(mc9Var, background, M2, null, null);
        mc9Var.setPadding(cn.M(14.0f), 0, cn.M(14.0f), 0);
        addView(mc9Var, eff.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setProgressColor(d7c.v0(null, d7c.wi, false));
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
