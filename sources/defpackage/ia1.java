package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class ia1 extends FrameLayout implements ptb {
    public final m09 a;
    public final e19 b;
    public TLRPC.Chat c;

    public ia1(Context context) {
        super(context);
        int i;
        int M;
        String M0 = qf6.M0(2131743078, null);
        e19 e19Var = new e19(context);
        this.b = e19Var;
        int ceil = (int) Math.ceil(e19Var.getPaint().measureText(M0));
        m09 m09Var = new m09(context, null);
        this.a = m09Var;
        m09Var.O0 = true;
        m09Var.G0 = true;
        if (qf6.a0) {
            i = pl.M(44.0f) + ceil;
        } else {
            i = 0;
        }
        if (qf6.a0) {
            M = 0;
        } else {
            M = pl.M(44.0f) + ceil;
        }
        m09Var.setPadding(i, 0, M, 0);
        m09Var.c0 = 0;
        m09Var.d0 = -pl.M(4.0f);
        addView(m09Var, sye.c(-1.0f, -1));
        e19Var.setText(M0);
        e19Var.setTextSize(1, 14.0f);
        uub.X(e19Var, wtb.Ji, null);
        e19Var.setProgressColor(wtb.w0(null, wtb.Ei, false));
        int i2 = wtb.Yl;
        int w0 = wtb.w0(null, i2, false);
        wtb.w0(null, wtb.Hi, false);
        e19Var.setBackground(otb.e(w0, 16.0f));
        Drawable background = e19Var.getBackground();
        qub M2 = uub.M(i2);
        e19Var.setBackground(background);
        uub.j(e19Var, background, M2, null, null);
        e19Var.setPadding(pl.M(14.0f), 0, pl.M(14.0f), 0);
        addView(e19Var, sye.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setProgressColor(wtb.w0(null, wtb.Ei, false));
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
