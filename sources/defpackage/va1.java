package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class va1 extends FrameLayout implements xxb {
    public final h49 a;
    public final a59 b;
    public TLRPC.Chat c;

    public va1(Context context) {
        super(context);
        int i;
        int M;
        String M0 = ii6.M0(2131742996, null);
        a59 a59Var = new a59(context);
        this.b = a59Var;
        int ceil = (int) Math.ceil(a59Var.getPaint().measureText(M0));
        h49 h49Var = new h49(context, null);
        this.a = h49Var;
        h49Var.N0 = true;
        h49Var.F0 = true;
        if (ii6.a0) {
            i = bm.M(44.0f) + ceil;
        } else {
            i = 0;
        }
        if (ii6.a0) {
            M = 0;
        } else {
            M = bm.M(44.0f) + ceil;
        }
        h49Var.setPadding(i, 0, M, 0);
        h49Var.b0 = 0;
        h49Var.c0 = -bm.M(4.0f);
        addView(h49Var, j3f.c(-1.0f, -1));
        a59Var.setText(M0);
        a59Var.setTextSize(1, 14.0f);
        gzb.X(a59Var, eyb.Bi, null);
        a59Var.setProgressColor(eyb.v0(null, eyb.wi, false));
        int i2 = eyb.Ql;
        int v0 = eyb.v0(null, i2, false);
        eyb.v0(null, eyb.zi, false);
        a59Var.setBackground(wxb.e(v0, 16.0f));
        Drawable background = a59Var.getBackground();
        czb M2 = gzb.M(i2);
        a59Var.setBackground(background);
        gzb.j(a59Var, background, M2, null, null);
        a59Var.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
        addView(a59Var, j3f.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setProgressColor(eyb.v0(null, eyb.wi, false));
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
