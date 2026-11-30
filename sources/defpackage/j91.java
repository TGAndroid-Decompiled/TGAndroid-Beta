package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class j91 extends FrameLayout implements qrb {
    public final qy8 a;
    public final jz8 b;
    public TLRPC.Chat c;

    public j91(Context context) {
        super(context);
        int i;
        int M;
        String M0 = xd6.M0(2131743086, null);
        jz8 jz8Var = new jz8(context);
        this.b = jz8Var;
        int ceil = (int) Math.ceil(jz8Var.getPaint().measureText(M0));
        qy8 qy8Var = new qy8(context, null);
        this.a = qy8Var;
        qy8Var.O0 = true;
        qy8Var.G0 = true;
        if (xd6.a0) {
            i = hl.M(44.0f) + ceil;
        } else {
            i = 0;
        }
        if (xd6.a0) {
            M = 0;
        } else {
            M = hl.M(44.0f) + ceil;
        }
        qy8Var.setPadding(i, 0, M, 0);
        qy8Var.c0 = 0;
        qy8Var.d0 = -hl.M(4.0f);
        addView(qy8Var, rwe.c(-1.0f, -1));
        jz8Var.setText(M0);
        jz8Var.setTextSize(1, 14.0f);
        vsb.X(jz8Var, xrb.Ji, null);
        jz8Var.setProgressColor(xrb.w0(null, xrb.Ei, false));
        int i2 = xrb.Yl;
        int w0 = xrb.w0(null, i2, false);
        xrb.w0(null, xrb.Hi, false);
        jz8Var.setBackground(prb.e(w0, 16.0f));
        Drawable background = jz8Var.getBackground();
        rsb M2 = vsb.M(i2);
        jz8Var.setBackground(background);
        vsb.j(jz8Var, background, M2, null, null);
        jz8Var.setPadding(hl.M(14.0f), 0, hl.M(14.0f), 0);
        addView(jz8Var, rwe.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setProgressColor(xrb.w0(null, xrb.Ei, false));
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
