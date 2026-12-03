package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class cr8 extends pq8 {
    public static cr8 J2;
    public final n8 H2;
    public final String I2;

    public cr8(e eVar, int i, TLRPC.User user, xz4 xz4Var, String str, boolean z, rtb rtbVar) {
        super(eVar, i, user, xz4Var, null, rtbVar);
        this.I2 = str;
        t31.a((FrameLayout) this.b, new nz((byte) 12));
        if (!z) {
            lc9 lc9Var = this.j1;
            int i2 = this.s0;
            lc9Var.setPadding(i2, 0, i2, ol.M(68.0f));
            n8 n8Var = new n8(getContext(), this.H0);
            this.H2 = n8Var;
            n8Var.setOnClickListener(new nv7(this, (byte) 26));
            n8 n8Var2 = this.H2;
            n8Var2.e = true;
            a61 a61Var = n8Var2.a;
            a61Var.setEnabled(true);
            a61Var.i(of6.M0(2131749456, null), false, true);
            uub.h(wtb.h5, n8Var2.c, n8Var2.b);
            this.b.addView(this.H2, sye.d(-1, 68.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        F();
    }

    @Override
    public final void E() {
        super.E();
        J2 = null;
    }

    @Override
    public final int V0() {
        return 6;
    }

    @Override
    public final void W0(View view) {
        ((h96) view).setSlug(this.I2);
    }

    @Override
    public final View X0(Context context, int i) {
        if (i == 6) {
            h96 h96Var = new h96(context, this.H0);
            h96Var.setPadding(0, 0, 0, ol.M(8.0f));
            return h96Var;
        }
        return null;
    }

    @Override
    public final void Z0(boolean z) {
        super.Z0(z);
        this.G2.setLineSpacing(ol.M(2.0f), 1.0f);
        ((ViewGroup.MarginLayoutParams) this.G2.getLayoutParams()).bottomMargin = ol.M(14.0f);
        ((ViewGroup.MarginLayoutParams) this.G2.getLayoutParams()).topMargin = ol.M(12.0f);
        this.G2.setText(ol.H2(ol.O2(of6.M0(2131749460, "GiftPremiumAboutThisLink"), wtb.Xc, 0, new ar8(this, (byte) 0), null), ol.T2(of6.M0(2131749459, "GiftPremiumAboutThisLinkEnd")), "%1$s"));
    }

    @Override
    public final void a1() {
        int i = this.W1;
        this.X1 = i;
        this.Y1 = i + 1;
        int i2 = i + 2;
        this.W1 = i2;
        this.Z1 = i2;
        this.a2 = i2;
        int size = this.O1.size() + i2;
        this.b2 = size;
        this.W1 = size + 1;
        this.c2 = size;
    }
}
