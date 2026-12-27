package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class fc1 extends FrameLayout implements hrd {
    public final pc9 a;
    public final id9 b;
    public TLRPC.Chat c;

    public fc1(Context context) {
        super(context);
        int i;
        int M;
        String M0 = qo6.M0(2131742887, null);
        id9 id9Var = new id9(context);
        this.b = id9Var;
        int ceil = (int) Math.ceil(id9Var.getPaint().measureText(M0));
        pc9 pc9Var = new pc9(context, null);
        this.a = pc9Var;
        pc9Var.Q0 = true;
        pc9Var.I0 = true;
        if (qo6.a0) {
            i = an.M(44.0f) + ceil;
        } else {
            i = 0;
        }
        if (qo6.a0) {
            M = 0;
        } else {
            M = an.M(44.0f) + ceil;
        }
        pc9Var.setPadding(i, 0, M, 0);
        pc9Var.e0 = 0;
        pc9Var.f0 = -an.M(4.0f);
        addView(pc9Var, tzg.c(-1.0f, -1));
        id9Var.setText(M0);
        id9Var.setTextSize(1, 14.0f);
        qsd.X(id9Var, ord.Bi, null);
        id9Var.setProgressColor(ord.v0(null, ord.wi, false));
        int i2 = ord.Ql;
        int v0 = ord.v0(null, i2, false);
        ord.v0(null, ord.zi, false);
        id9Var.setBackground(grd.e(v0, 16.0f));
        Drawable background = id9Var.getBackground();
        msd M2 = qsd.M(i2);
        id9Var.setBackground(background);
        qsd.j(id9Var, background, M2, null, null);
        id9Var.setPadding(an.M(14.0f), 0, an.M(14.0f), 0);
        addView(id9Var, tzg.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setProgressColor(ord.v0(null, ord.wi, false));
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
