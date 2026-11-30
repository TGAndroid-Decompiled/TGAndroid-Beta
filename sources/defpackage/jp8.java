package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class jp8 extends wo8 {
    public static jp8 N2;
    public final n8 L2;
    public final String M2;

    public jp8(e eVar, int i, TLRPC.User user, hy4 hy4Var, String str, boolean z, trb trbVar) {
        super(eVar, i, user, hy4Var, null, trbVar);
        this.M2 = str;
        w21.a((FrameLayout) this.b, new oy((byte) 11));
        if (!z) {
            ra9 ra9Var = this.n1;
            int i2 = this.u0;
            ra9Var.setPadding(i2, 0, i2, hl.M(68.0f));
            n8 n8Var = new n8(getContext(), this.J0);
            this.L2 = n8Var;
            n8Var.setOnClickListener(new tt7(this, (byte) 26));
            n8 n8Var2 = this.L2;
            n8Var2.e = true;
            d51 d51Var = n8Var2.a;
            d51Var.setEnabled(true);
            d51Var.i(xd6.M0(2131749456, null), false, true);
            vsb.h(xrb.h5, n8Var2.c, n8Var2.b);
            this.b.addView(this.L2, rwe.d(-1, 68.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        J();
    }

    @Override
    public final void H() {
        super.H();
        N2 = null;
    }

    @Override
    public final int b1() {
        return 6;
    }

    @Override
    public final void c1(View view) {
        ((r76) view).setSlug(this.M2);
    }

    @Override
    public final View d1(Context context, int i) {
        if (i == 6) {
            r76 r76Var = new r76(context, this.J0);
            r76Var.setPadding(0, 0, 0, hl.M(8.0f));
            return r76Var;
        }
        return null;
    }

    @Override
    public final void f1(boolean z) {
        super.f1(z);
        this.K2.setLineSpacing(hl.M(2.0f), 1.0f);
        ((ViewGroup.MarginLayoutParams) this.K2.getLayoutParams()).bottomMargin = hl.M(14.0f);
        ((ViewGroup.MarginLayoutParams) this.K2.getLayoutParams()).topMargin = hl.M(12.0f);
        this.K2.setText(hl.H2(hl.O2(xd6.M0(2131749460, "GiftPremiumAboutThisLink"), xrb.Xc, 0, new hp8(this, (byte) 0), null), hl.T2(xd6.M0(2131749459, "GiftPremiumAboutThisLinkEnd")), "%1$s"));
    }

    @Override
    public final void g1() {
        int i = this.a2;
        this.b2 = i;
        this.c2 = i + 1;
        int i2 = i + 2;
        this.a2 = i2;
        this.d2 = i2;
        this.e2 = i2;
        int size = this.S1.size() + i2;
        this.f2 = size;
        this.a2 = size + 1;
        this.g2 = size;
    }
}
