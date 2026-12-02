package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class ha1 extends FrameLayout implements ptb {
    public final l09 a;
    public final e19 b;
    public TLRPC.Chat c;

    public ha1(Context context) {
        super(context);
        int i;
        int M;
        String M0 = pf6.M0(2131743080, null);
        e19 e19Var = new e19(context);
        this.b = e19Var;
        int ceil = (int) Math.ceil(e19Var.getPaint().measureText(M0));
        l09 l09Var = new l09(context, null);
        this.a = l09Var;
        l09Var.O0 = true;
        l09Var.G0 = true;
        if (pf6.a0) {
            i = ol.M(44.0f) + ceil;
        } else {
            i = 0;
        }
        if (pf6.a0) {
            M = 0;
        } else {
            M = ol.M(44.0f) + ceil;
        }
        l09Var.setPadding(i, 0, M, 0);
        l09Var.c0 = 0;
        l09Var.d0 = -ol.M(4.0f);
        addView(l09Var, tye.c(-1.0f, -1));
        e19Var.setText(M0);
        e19Var.setTextSize(1, 14.0f);
        vub.X(e19Var, xtb.Ji, null);
        e19Var.setProgressColor(xtb.w0(null, xtb.Ei, false));
        int i2 = xtb.Yl;
        int w0 = xtb.w0(null, i2, false);
        xtb.w0(null, xtb.Hi, false);
        e19Var.setBackground(otb.e(w0, 16.0f));
        Drawable background = e19Var.getBackground();
        rub M2 = vub.M(i2);
        e19Var.setBackground(background);
        vub.j(e19Var, background, M2, null, null);
        e19Var.setPadding(ol.M(14.0f), 0, ol.M(14.0f), 0);
        addView(e19Var, tye.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setProgressColor(xtb.w0(null, xtb.Ei, false));
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
