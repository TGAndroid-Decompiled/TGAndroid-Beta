package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class na1 extends FrameLayout implements kvb {
    public final c29 a;
    public final u29 b;
    public TLRPC.Chat c;

    public na1(Context context) {
        super(context);
        int i;
        int M;
        String M0 = fg6.M0(2131743036, null);
        u29 u29Var = new u29(context);
        this.b = u29Var;
        int ceil = (int) Math.ceil(u29Var.getPaint().measureText(M0));
        c29 c29Var = new c29(context, null);
        this.a = c29Var;
        c29Var.N0 = true;
        c29Var.F0 = true;
        if (fg6.a0) {
            i = ul.M(44.0f) + ceil;
        } else {
            i = 0;
        }
        if (fg6.a0) {
            M = 0;
        } else {
            M = ul.M(44.0f) + ceil;
        }
        c29Var.setPadding(i, 0, M, 0);
        c29Var.b0 = 0;
        c29Var.c0 = -ul.M(4.0f);
        addView(c29Var, n0f.c(-1.0f, -1));
        u29Var.setText(M0);
        u29Var.setTextSize(1, 14.0f);
        qwb.X(u29Var, svb.Hi, null);
        u29Var.setProgressColor(svb.x0(null, svb.Ci, false));
        int i2 = svb.Wl;
        int x0 = svb.x0(null, i2, false);
        svb.x0(null, svb.Fi, false);
        u29Var.setBackground(jvb.e(x0, 16.0f));
        Drawable background = u29Var.getBackground();
        mwb M2 = qwb.M(i2);
        u29Var.setBackground(background);
        qwb.j(u29Var, background, M2, null, null);
        u29Var.setPadding(ul.M(14.0f), 0, ul.M(14.0f), 0);
        addView(u29Var, n0f.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setProgressColor(svb.x0(null, svb.Ci, false));
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
