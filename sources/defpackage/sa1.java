package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class sa1 extends FrameLayout implements fwb {
    public final m39 a;
    public final f49 b;
    public TLRPC.Chat c;

    public sa1(Context context) {
        super(context);
        int i;
        int M;
        String M0 = kh6.M0(2131743027, null);
        f49 f49Var = new f49(context);
        this.b = f49Var;
        int ceil = (int) Math.ceil(f49Var.getPaint().measureText(M0));
        m39 m39Var = new m39(context, null);
        this.a = m39Var;
        m39Var.N0 = true;
        m39Var.F0 = true;
        if (kh6.a0) {
            i = bm.M(44.0f) + ceil;
        } else {
            i = 0;
        }
        if (kh6.a0) {
            M = 0;
        } else {
            M = bm.M(44.0f) + ceil;
        }
        m39Var.setPadding(i, 0, M, 0);
        m39Var.b0 = 0;
        m39Var.c0 = -bm.M(4.0f);
        addView(m39Var, k1f.c(-1.0f, -1));
        f49Var.setText(M0);
        f49Var.setTextSize(1, 14.0f);
        lxb.X(f49Var, nwb.Hi, null);
        f49Var.setProgressColor(nwb.x0(null, nwb.Ci, false));
        int i2 = nwb.Wl;
        int x0 = nwb.x0(null, i2, false);
        nwb.x0(null, nwb.Fi, false);
        f49Var.setBackground(ewb.e(x0, 16.0f));
        Drawable background = f49Var.getBackground();
        hxb M2 = lxb.M(i2);
        f49Var.setBackground(background);
        lxb.j(f49Var, background, M2, null, null);
        f49Var.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
        addView(f49Var, k1f.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setProgressColor(nwb.x0(null, nwb.Ci, false));
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
