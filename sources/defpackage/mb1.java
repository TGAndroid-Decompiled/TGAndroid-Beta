package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class mb1 extends FrameLayout implements c6c {
    public final cb9 a;
    public final ub9 b;
    public TLRPC.Chat c;

    public mb1(Context context) {
        super(context);
        int i;
        int M;
        String M0 = on6.M0(2131742960, null);
        ub9 ub9Var = new ub9(context);
        this.b = ub9Var;
        int ceil = (int) Math.ceil(ub9Var.getPaint().measureText(M0));
        cb9 cb9Var = new cb9(context, null);
        this.a = cb9Var;
        cb9Var.Q0 = true;
        cb9Var.I0 = true;
        if (on6.a0) {
            i = cm.M(44.0f) + ceil;
        } else {
            i = 0;
        }
        if (on6.a0) {
            M = 0;
        } else {
            M = cm.M(44.0f) + ceil;
        }
        cb9Var.setPadding(i, 0, M, 0);
        cb9Var.e0 = 0;
        cb9Var.f0 = -cm.M(4.0f);
        addView(cb9Var, zdf.c(-1.0f, -1));
        ub9Var.setText(M0);
        ub9Var.setTextSize(1, 14.0f);
        m7c.X(ub9Var, j6c.Bi, null);
        ub9Var.setProgressColor(j6c.v0(null, j6c.wi, false));
        int i2 = j6c.Ql;
        int v0 = j6c.v0(null, i2, false);
        j6c.v0(null, j6c.zi, false);
        ub9Var.setBackground(b6c.e(v0, 16.0f));
        Drawable background = ub9Var.getBackground();
        i7c M2 = m7c.M(i2);
        ub9Var.setBackground(background);
        m7c.j(ub9Var, background, M2, null, null);
        ub9Var.setPadding(cm.M(14.0f), 0, cm.M(14.0f), 0);
        addView(ub9Var, zdf.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setProgressColor(j6c.v0(null, j6c.wi, false));
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
