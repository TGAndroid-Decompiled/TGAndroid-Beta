package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class ja1 extends FrameLayout implements tqb {
    public final rx8 a;
    public final jy8 b;
    public TLRPC.Chat c;

    public ja1(Context context) {
        super(context);
        int i;
        int L;
        String M0 = nd6.M0(2131743062, null);
        jy8 jy8Var = new jy8(context);
        this.b = jy8Var;
        int ceil = (int) Math.ceil(jy8Var.getPaint().measureText(M0));
        rx8 rx8Var = new rx8(context, null);
        this.a = rx8Var;
        rx8Var.O0 = true;
        rx8Var.G0 = true;
        if (nd6.a0) {
            i = hm.L(44.0f) + ceil;
        } else {
            i = 0;
        }
        if (nd6.a0) {
            L = 0;
        } else {
            L = hm.L(44.0f) + ceil;
        }
        rx8Var.setPadding(i, 0, L, 0);
        rx8Var.c0 = 0;
        rx8Var.d0 = -hm.L(4.0f);
        addView(rx8Var, dve.c(-1.0f, -1));
        jy8Var.setText(M0);
        jy8Var.setTextSize(1, 14.0f);
        asb.X(jy8Var, brb.Ji, null);
        jy8Var.setProgressColor(brb.w0(null, brb.Ei, false));
        int i2 = brb.Yl;
        int w0 = brb.w0(null, i2, false);
        brb.w0(null, brb.Hi, false);
        jy8Var.setBackground(sqb.e(w0, 16.0f));
        Drawable background = jy8Var.getBackground();
        wrb M = asb.M(i2);
        jy8Var.setBackground(background);
        asb.j(jy8Var, background, M, null, null);
        jy8Var.setPadding(hm.L(14.0f), 0, hm.L(14.0f), 0);
        addView(jy8Var, dve.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setProgressColor(brb.w0(null, brb.Ei, false));
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
