package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class va1 extends FrameLayout implements oxb {
    public final d49 a;
    public final w49 b;
    public TLRPC.Chat c;

    public va1(Context context) {
        super(context);
        int i;
        int M;
        String M0 = fi6.M0(2131742996, null);
        w49 w49Var = new w49(context);
        this.b = w49Var;
        int ceil = (int) Math.ceil(w49Var.getPaint().measureText(M0));
        d49 d49Var = new d49(context, null);
        this.a = d49Var;
        d49Var.N0 = true;
        d49Var.F0 = true;
        if (fi6.a0) {
            i = bm.M(44.0f) + ceil;
        } else {
            i = 0;
        }
        if (fi6.a0) {
            M = 0;
        } else {
            M = bm.M(44.0f) + ceil;
        }
        d49Var.setPadding(i, 0, M, 0);
        d49Var.b0 = 0;
        d49Var.c0 = -bm.M(4.0f);
        addView(d49Var, x2f.c(-1.0f, -1));
        w49Var.setText(M0);
        w49Var.setTextSize(1, 14.0f);
        xyb.X(w49Var, vxb.Bi, null);
        w49Var.setProgressColor(vxb.v0(null, vxb.wi, false));
        int i2 = vxb.Ql;
        int v0 = vxb.v0(null, i2, false);
        vxb.v0(null, vxb.zi, false);
        w49Var.setBackground(nxb.e(v0, 16.0f));
        Drawable background = w49Var.getBackground();
        tyb M2 = xyb.M(i2);
        w49Var.setBackground(background);
        xyb.j(w49Var, background, M2, null, null);
        w49Var.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
        addView(w49Var, x2f.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setProgressColor(vxb.v0(null, vxb.wi, false));
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
